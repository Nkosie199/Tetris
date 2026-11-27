package com.mygdx.tetris;

/** One step as soon as left or right is held, then repeated steps while it stays held, instead of one every frame. */
class SidewaysRepeat {
    private static final float REPEAT_DELAY = 0.17f;
    private static final float REPEAT_EVERY = 0.05f;

    private int heldDirection;
    private float timer;

    /** @param direction -1 for left, 1 for right, 0 for neither; returns how many steps to take (negative is left) */
    int steps(int direction, float delta) {
        if (direction == 0) {
            heldDirection = 0;
            return 0;
        }
        if (direction != heldDirection) {
            heldDirection = direction;
            timer = -REPEAT_DELAY;
            return direction;
        }
        timer += delta;
        int steps = 0;
        while (timer >= REPEAT_EVERY) {
            timer -= REPEAT_EVERY;
            steps += direction;
        }
        return steps;
    }

    void reset() {
        heldDirection = 0;
    }
}
