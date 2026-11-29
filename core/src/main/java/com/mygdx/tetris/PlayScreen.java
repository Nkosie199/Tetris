package com.mygdx.tetris;

import com.badlogic.gdx.Input.Keys;
import com.badlogic.gdx.ScreenAdapter;
import com.mygdx.tetris.ui.Button;
import com.mygdx.tetris.ui.ButtonPainter;
import com.mygdx.tetris.ui.Canvas;
import com.mygdx.tetris.ui.Icon;
import com.mygdx.tetris.ui.Keyboard;
import com.mygdx.tetris.ui.OverlayMenu;
import com.mygdx.tetris.ui.Palette;
import com.mygdx.tetris.ui.Pointers;
import java.util.ArrayList;
import java.util.List;

/** One game: playing, paused (with a menu), or over (with the score and a menu). */
class PlayScreen extends ScreenAdapter {
    private static final float MAX_FRAME = 0.25f;
    // Stops taps made in the last moment of a game from choosing something on the game-over menu.
    private static final float OVER_MENU_DELAY = 0.8f;

    private enum State { PLAYING, PAUSED, OVER }

    private final StackAttack game;
    private final Canvas canvas;
    private final GameSettings settings;
    private final Pointers pointers;
    private final TouchPad pad = new TouchPad();
    private final PlayControls controls = new PlayControls(pad);
    private final BoardPainter painter = new BoardPainter();
    private final Button resume = new Button("Keep playing", Icon.PLAY, Palette.GO);
    private final Button restart = new Button("Start again", Icon.RESTART, Palette.ACTION);
    private final Button quit = new Button("Menu", Icon.HOME, Palette.CALM);
    private final Button again = new Button("Play again", Icon.RESTART, Palette.GO);
    private final Button menu = new Button("Menu", Icon.HOME, Palette.CALM);
    private final OverlayMenu pauseMenu = new OverlayMenu("Paused", resume, restart, quit);
    private final OverlayMenu overMenu = new OverlayMenu("Game over", again, menu);
    private Board board;
    private PlayLayout layout;
    private final List<Button> playButtons = new ArrayList<>();
    private State state;
    private float overFor;

    PlayScreen(StackAttack game) {
        this.game = game;
        this.canvas = game.canvas();
        this.settings = game.settings();
        this.pointers = new Pointers(canvas);
        newGame();
        arrange();
    }

    /** Lays the screen out for the window's shape and whether on-screen buttons are wanted. */
    private void arrange() {
        boolean buttons = settings.showTouchButtons();
        layout = PlayLayout.arrange(pad, buttons, Canvas.isWideWindow());
        pauseMenu.layout(layout.board);
        overMenu.layout(layout.board);
        playButtons.clear();
        if (buttons) {
            playButtons.addAll(pad.moves());
        }
        playButtons.add(pad.pause);
    }

    @Override
    public void resize(int width, int height) {
        arrange();
    }

    private void newGame() {
        board = new Board(settings.pace());
        controls.reset();
        state = State.PLAYING;
        overFor = 0;
    }

    @Override
    public void render(float delta) {
        float frame = Math.min(delta, MAX_FRAME);
        canvas.setWorldSize(layout.width, layout.height);
        switch (state) {
            case PLAYING:
                play(frame);
                break;
            case PAUSED:
                choose(pauseMenu);
                break;
            default:
                overFor += delta;
                choose(overMenu);
                break;
        }
        if (game.getScreen() == this) {
            draw();
        }
    }

    private void play(float delta) {
        pointers.update(playButtons);
        controls.read(pointers, settings.showTouchButtons() ? null : layout.board, delta);
        if (controls.pause()) {
            state = State.PAUSED;
            return;
        }
        applyMoves();
        board.update(delta, controls.faster());
        if (board.isGameOver()) {
            boolean best = game.bestScore().record(board.getScore());
            overMenu.setMessage("Score " + board.getScore() + (best ? "\nNew best score!" : ""));
            state = State.OVER;
        }
    }

    private void applyMoves() {
        for (int i = controls.sideways(); i < 0; i++) {
            board.moveLeft();
        }
        for (int i = controls.sideways(); i > 0; i--) {
            board.moveRight();
        }
        if (controls.turn()) {
            board.rotate();
        }
        if (controls.drop()) {
            board.hardDrop();
        }
    }

    private void choose(OverlayMenu overlay) {
        pointers.update(overlay.buttons());
        if (overlay == overMenu && overFor < OVER_MENU_DELAY) {
            return;
        }
        Button chosen = overlay.chosen(pointers);
        if (Keyboard.justPressed(Keys.P, Keys.ESCAPE, Keys.BACK)) {
            chosen = overlay == pauseMenu ? resume : menu;
        }
        if (chosen == resume) {
            state = State.PLAYING;
        } else if (chosen == restart || chosen == again) {
            newGame();
        } else if (chosen == quit || chosen == menu) {
            game.showMenu();
        }
    }

    private void draw() {
        canvas.begin(StackAttack.BACKGROUND);
        painter.draw(canvas, layout, board, game.bestScore().value(), settings.showLandingGuide());
        ButtonPainter.draw(canvas, playButtons, null, state == State.PLAYING ? pointers : null);
        if (state == State.PAUSED) {
            pauseMenu.draw(canvas, pointers);
        } else if (state == State.OVER) {
            overMenu.draw(canvas, pointers);
        }
    }

    /** The browser tab or app lost focus: stop the game rather than let blocks pile up unseen. */
    @Override
    public void pause() {
        if (state == State.PLAYING) {
            state = State.PAUSED;
        }
    }
}
