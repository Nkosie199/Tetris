package com.mygdx.tetris;

import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer.ShapeType;
import com.mygdx.tetris.ui.Button;
import com.mygdx.tetris.ui.ButtonMenu;
import com.mygdx.tetris.ui.ButtonPainter;
import com.mygdx.tetris.ui.Canvas;
import com.mygdx.tetris.ui.Fonts;
import com.mygdx.tetris.ui.Icon;
import com.mygdx.tetris.ui.Palette;
import com.mygdx.tetris.ui.Pointers;

/** The first screen: the name, the best score, and big Play, How to play and Settings buttons. */
class MenuScreen extends ScreenAdapter {
    private static final float SHORT_SIDE = 720f;
    private static final float BLOCK = 30f;
    private static final int[][] TITLE_BLOCKS = {{0, 0, 2}, {1, 0, 2}, {2, 0, 2}, {3, 0, 2}, {5, 0, 3}, {6, 0, 3},
        {6, 1, 3}, {7, 1, 3}, {9, 0, 5}, {10, 0, 5}, {9, 1, 5}, {10, 1, 5}};

    private final StackAttack game;
    private final Canvas canvas;
    private final Pointers pointers;
    private final Button play = new Button("Play", Icon.PLAY, Palette.GO);
    private final Button help = new Button("How to play", Icon.HELP, Palette.INFO);
    private final Button settings = new Button("Settings", Icon.GEAR, Palette.CALM);
    private final ButtonMenu menu = new ButtonMenu(play, help, settings);

    MenuScreen(StackAttack game) {
        this.game = game;
        this.canvas = game.canvas();
        this.pointers = new Pointers(canvas);
    }

    @Override
    public void render(float delta) {
        canvas.matchWindow(SHORT_SIDE);
        float width = Math.min(canvas.width() - 60f, 460f);
        menu.layoutColumn(canvas.width() / 2f, canvas.height() * 0.62f, width, 112f, 28f);
        pointers.update(menu.buttons());
        Button chosen = menu.chosen(pointers);
        if (chosen == play) {
            game.play();
            return;
        }
        if (chosen == help) {
            game.showHelp();
            return;
        }
        if (chosen == settings) {
            game.showSettings();
            return;
        }
        draw();
    }

    private void draw() {
        canvas.begin(StackAttack.BACKGROUND);
        float top = canvas.height() * 0.9f;
        drawBlocks(top);
        canvas.batch().begin();
        canvas.centredText("Stack Attack", canvas.width() / 2f, top - 2.6f * BLOCK, canvas.width(), Fonts.TITLE,
            Palette.TEXT);
        int best = game.bestScore().value();
        if (best > 0) {
            canvas.centredText("Best score: " + best, canvas.width() / 2f, top - 2.6f * BLOCK - 90f, canvas.width(),
                Fonts.BODY, Palette.HIGHLIGHT);
        }
        canvas.batch().end();
        ButtonPainter.draw(canvas, menu.buttons(), menu.focused(), pointers);
    }

    private void drawBlocks(float top) {
        ShapeRenderer shapes = canvas.shapes();
        float left = canvas.width() / 2f - 5.5f * BLOCK;
        shapes.begin(ShapeType.Filled);
        for (int[] block : TITLE_BLOCKS) {
            shapes.setColor(SquareColors.getColorByID(block[2]));
            shapes.rect(left + block[0] * BLOCK + 1, top - (block[1] + 1) * BLOCK + 1, BLOCK - 2, BLOCK - 2);
        }
        shapes.end();
    }
}
