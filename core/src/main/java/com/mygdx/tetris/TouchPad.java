package com.mygdx.tetris;

import com.mygdx.tetris.ui.Button;
import com.mygdx.tetris.ui.Icon;
import com.mygdx.tetris.ui.Palette;
import java.util.Arrays;
import java.util.List;

/** The big on-screen buttons for phones and tablets, plus the pause button every player sees. */
class TouchPad {
    final Button left = new Button("Left", Icon.LEFT, Palette.PAD);
    final Button right = new Button("Right", Icon.RIGHT, Palette.PAD);
    final Button down = new Button("Faster", Icon.DOWN, Palette.PAD);
    final Button turn = new Button("Turn", Icon.TURN, Palette.INFO);
    final Button drop = new Button("Drop", Icon.DROP, Palette.ACTION);
    final Button pause = new Button("Pause", Icon.PAUSE, Palette.CALM);

    List<Button> moves() {
        return Arrays.asList(left, right, down, turn, drop);
    }
}
