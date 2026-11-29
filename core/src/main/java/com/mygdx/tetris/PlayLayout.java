package com.mygdx.tetris;

import com.badlogic.gdx.math.Rectangle;
import com.mygdx.tetris.ui.Button;

/**
 * Where the board, the side panel and the on-screen buttons go, in world units. With buttons, a tall screen gets a
 * row of them under the board and a wide screen gets a cluster either side, so thumbs never cover the board.
 */
final class PlayLayout {
    static final float CELL = 35f;
    static final float BOARD_WIDTH = Board.COLS * CELL;
    static final float BOARD_HEIGHT = Board.ROWS * CELL;
    static final float PANEL_GAP = 15f;
    private static final float PANEL_WIDTH = 170f;
    private static final float PLAY_WIDTH = BOARD_WIDTH + PANEL_WIDTH;
    private static final float ROW_HEIGHT = 200f;
    private static final float SIDE_WIDTH = 230f;
    private static final float GAP = 10f;

    final float width;
    final float height;
    final Rectangle board;

    private PlayLayout(float width, float height, float boardX, float boardY) {
        this.width = width;
        this.height = height;
        this.board = new Rectangle(boardX, boardY, BOARD_WIDTH, BOARD_HEIGHT);
    }

    float panelX() {
        return board.x + BOARD_WIDTH + PANEL_GAP;
    }

    float panelWidth() {
        return PANEL_WIDTH - PANEL_GAP - 5f;
    }

    /** Places the pad's buttons and returns where everything else goes. */
    static PlayLayout arrange(TouchPad pad, boolean showButtons, boolean wideWindow) {
        PlayLayout layout;
        if (!showButtons) {
            layout = new PlayLayout(PLAY_WIDTH, BOARD_HEIGHT, 0, 0);
        } else if (wideWindow) {
            layout = new PlayLayout(SIDE_WIDTH + PLAY_WIDTH + SIDE_WIDTH, BOARD_HEIGHT, SIDE_WIDTH, 0);
            placeEitherSide(pad, layout);
        } else {
            layout = new PlayLayout(PLAY_WIDTH, BOARD_HEIGHT + ROW_HEIGHT, 0, ROW_HEIGHT);
            placeInRow(pad);
        }
        pad.pause.place(layout.panelX(), layout.board.y + BOARD_HEIGHT - 80f, layout.panelWidth(), 70f);
        return layout;
    }

    private static void placeInRow(TouchPad pad) {
        float size = (PLAY_WIDTH - 6 * GAP) / 5f;
        float y = (ROW_HEIGHT - size * 1.6f) / 2f;
        float x = GAP;
        for (Button button : pad.moves()) {
            button.place(x, y, size, size * 1.6f);
            x += size + GAP;
        }
    }

    /** Left thumb: left, right and faster. Right thumb: turn and drop. */
    private static void placeEitherSide(TouchPad pad, PlayLayout layout) {
        float half = (SIDE_WIDTH - 3 * GAP) / 2f;
        float full = SIDE_WIDTH - 2 * GAP;
        pad.left.place(GAP, 40f, half, 220f);
        pad.right.place(2 * GAP + half, 40f, half, 220f);
        pad.down.place(GAP, 280f, full, 150f);
        float rightX = layout.width - SIDE_WIDTH + GAP;
        pad.turn.place(rightX, 280f, full, 220f);
        pad.drop.place(rightX, 40f, full, 220f);
    }
}
