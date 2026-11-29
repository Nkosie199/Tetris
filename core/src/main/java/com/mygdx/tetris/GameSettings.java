package com.mygdx.tetris;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input.Peripheral;
import com.badlogic.gdx.Preferences;
import com.mygdx.tetris.ui.Choice;
import java.util.Arrays;
import java.util.List;

/** The player's settings, kept between visits (in the browser's storage on the web). */
class GameSettings {
    private static final int AUTO = 0;
    private static final int ALWAYS = 1;
    private static final float[] PACES = {1.7f, 1f, 0.7f};

    private final Choice touchButtons;
    private final Choice speed;
    private final Choice landingGuide;

    GameSettings(Preferences store) {
        touchButtons = new Choice(store, "touchButtons", "On-screen buttons", AUTO, "Auto", "Always", "Off");
        speed = new Choice(store, "speed", "Speed", 1, "Gentle", "Normal", "Fast");
        landingGuide = new Choice(store, "landingGuide", "Show where it lands", 0, "On", "Off");
    }

    List<Choice> all() {
        return Arrays.asList(touchButtons, speed, landingGuide);
    }

    /** "Auto" shows them on phones and tablets, and hides them where there's no touch screen. */
    boolean showTouchButtons() {
        switch (touchButtons.index()) {
            case AUTO:
                return Gdx.input.isPeripheralAvailable(Peripheral.MultitouchScreen);
            case ALWAYS:
                return true;
            default:
                return false;
        }
    }

    float pace() {
        return PACES[speed.index()];
    }

    boolean showLandingGuide() {
        return landingGuide.index() == 0;
    }
}
