package com.mygdx.tetris;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input.Keys;
import com.badlogic.gdx.Preferences;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Color;
import com.mygdx.tetris.ui.Canvas;
import com.mygdx.tetris.ui.HelpScreen;
import com.mygdx.tetris.ui.SettingsScreen;

/** Stack Attack: holds what every screen shares and moves between the menu, help, settings and a game. */
public class StackAttack extends Game {
    static final Color BACKGROUND = new Color(0.02f, 0.03f, 0.08f, 1f);

    private Canvas canvas;
    private GameSettings settings;
    private BestScore bestScore;

    @Override
    public void create() {
        canvas = new Canvas("calibri");
        Preferences store = Gdx.app.getPreferences("stack-attack");
        settings = new GameSettings(store);
        bestScore = new BestScore(store);
        Gdx.input.setCatchKey(Keys.BACK, true);
        showMenu();
    }

    void showMenu() {
        setScreen(new MenuScreen(this));
    }

    void play() {
        setScreen(new PlayScreen(this));
    }

    void showHelp() {
        setScreen(new HelpScreen(canvas, BACKGROUND, HowToPlay.GOAL, HowToPlay.ROWS, this::showMenu));
    }

    void showSettings() {
        setScreen(new SettingsScreen(canvas, BACKGROUND, settings.all(), this::showMenu));
    }

    @Override
    public void setScreen(Screen screen) {
        Screen previous = getScreen();
        super.setScreen(screen);
        if (previous != null) {
            previous.dispose();
        }
    }

    @Override
    public void resize(int width, int height) {
        canvas.resize(width, height);
        super.resize(width, height);
    }

    @Override
    public void dispose() {
        if (getScreen() != null) {
            getScreen().dispose();
        }
        canvas.dispose();
    }

    Canvas canvas() {
        return canvas;
    }

    GameSettings settings() {
        return settings;
    }

    BestScore bestScore() {
        return bestScore;
    }
}
