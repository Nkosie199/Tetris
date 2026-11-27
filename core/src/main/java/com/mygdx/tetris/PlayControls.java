package com.mygdx.tetris;

import com.badlogic.gdx.Input.Keys;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;
import com.mygdx.tetris.ui.Keyboard;
import com.mygdx.tetris.ui.Pointers;

/**
 * Turns keys, on-screen buttons, and (when the buttons are hidden) taps on the board into moves. Read once a frame
 * with {@link #read}; the answers hold until the next read.
 */
class PlayControls {
    private final TouchPad pad;
    private final SidewaysRepeat repeat = new SidewaysRepeat();
    private int sideways;
    private boolean turn;
    private boolean drop;
    private boolean faster;
    private boolean pause;

    PlayControls(TouchPad pad) {
        this.pad = pad;
    }

    /** @param pointers already updated this frame; @param board where taps count, or null when buttons are shown */
    void read(Pointers pointers, Rectangle board, float delta) {
        int held = heldDirection(pointers);
        sideways = repeat.steps(held, delta);
        turn = Keyboard.justPressed(Keys.UP, Keys.W, Keys.X) || pointers.justPressed(pad.turn);
        drop = Keyboard.justPressed(Keys.SPACE) || pointers.justPressed(pad.drop);
        faster = Keyboard.held(Keys.DOWN, Keys.S) || pointers.isHeld(pad.down);
        pause = Keyboard.justPressed(Keys.P, Keys.ESCAPE, Keys.BACK) || pointers.justPressed(pad.pause);
        if (board != null) {
            readBoardTap(pointers.tapPoint(), board);
        }
    }

    private int heldDirection(Pointers pointers) {
        if (Keyboard.held(Keys.LEFT, Keys.A) || pointers.isHeld(pad.left)) {
            return -1;
        }
        if (Keyboard.held(Keys.RIGHT, Keys.D) || pointers.isHeld(pad.right)) {
            return 1;
        }
        return 0;
    }

    /** Bottom fifth drops, left and right thirds move, the middle turns. */
    private void readBoardTap(Vector2 tap, Rectangle board) {
        if (tap == null || !board.contains(tap)) {
            return;
        }
        float x = tap.x - board.x;
        float y = tap.y - board.y;
        if (y < board.height * 0.2f) {
            drop = true;
        } else if (x < board.width / 3f) {
            sideways--;
        } else if (x > board.width * 2f / 3f) {
            sideways++;
        } else {
            turn = true;
        }
    }

    void reset() {
        repeat.reset();
    }

    int sideways() {
        return sideways;
    }

    boolean turn() {
        return turn;
    }

    boolean drop() {
        return drop;
    }

    boolean faster() {
        return faster;
    }

    boolean pause() {
        return pause;
    }
}
