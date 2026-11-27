package com.mygdx.tetris;

import com.mygdx.tetris.ui.HelpRow;
import com.mygdx.tetris.ui.Icon;
import java.util.Arrays;
import java.util.List;

/** What the "How to play" screen says. */
final class HowToPlay {
    static final String GOAL = "Blocks fall from the top. Fill a whole row and it disappears!\n"
        + "Don't let the blocks reach the top.";

    static final List<HelpRow> ROWS = Arrays.asList(
        new HelpRow(Icon.LEFT, "Move left (hold to keep going)", "Left arrow or A"),
        new HelpRow(Icon.RIGHT, "Move right (hold to keep going)", "Right arrow or D"),
        new HelpRow(Icon.TURN, "Turn the block", "Up arrow, W or X"),
        new HelpRow(Icon.DOWN, "Fall faster while held", "Down arrow or S"),
        new HelpRow(Icon.DROP, "Drop it all the way down", "Space"),
        new HelpRow(Icon.PAUSE, "Pause", "P or Esc"));

    private HowToPlay() {
    }
}
