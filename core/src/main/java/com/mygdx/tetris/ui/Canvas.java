package com.mygdx.tetris.ui;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.Texture.TextureFilter;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.Align;
import com.badlogic.gdx.utils.Disposable;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.FitViewport;

/** What every screen draws with: one view of the world, the shape and sprite renderers, and the font. */
public class Canvas implements Disposable {
    private final FitViewport viewport = new FitViewport(1, 1);
    private final ShapeRenderer shapes = new ShapeRenderer();
    private final SpriteBatch batch = new SpriteBatch();
    private final BitmapFont font;

    public Canvas(String fontName) {
        font = new BitmapFont(Gdx.files.internal(fontName + ".fnt"), Gdx.files.internal(fontName + ".png"), false);
        font.getRegion().getTexture().setFilter(TextureFilter.Linear, TextureFilter.Linear);
        font.setUseIntegerPositions(false);
    }

    /** Sets how many world units the screen shows; the window keeps that shape, with bars on the spare sides. */
    public void setWorldSize(float width, float height) {
        if (viewport.getWorldWidth() == width && viewport.getWorldHeight() == height) {
            return;
        }
        viewport.setWorldSize(width, height);
        viewport.update(Gdx.graphics.getWidth(), Gdx.graphics.getHeight(), true);
    }

    /** Makes the world the window's shape, its shorter side {@code shortSide} units long: no bars around menus. */
    public void matchWindow(float shortSide) {
        float w = Math.max(1, Gdx.graphics.getWidth());
        float h = Math.max(1, Gdx.graphics.getHeight());
        if (w > h) {
            setWorldSize(shortSide * w / h, shortSide);
        } else {
            setWorldSize(shortSide, shortSide * h / w);
        }
    }

    public void resize(int width, int height) {
        viewport.update(width, height, true);
    }

    public float width() {
        return viewport.getWorldWidth();
    }

    public float height() {
        return viewport.getWorldHeight();
    }

    public static boolean isWideWindow() {
        return Gdx.graphics.getWidth() > Gdx.graphics.getHeight();
    }

    public void begin(Color background) {
        ScreenUtils.clear(background);
        viewport.apply();
        shapes.setProjectionMatrix(viewport.getCamera().combined);
        batch.setProjectionMatrix(viewport.getCamera().combined);
        Gdx.gl.glEnable(GL20.GL_BLEND);
    }

    public ShapeRenderer shapes() {
        return shapes;
    }

    public SpriteBatch batch() {
        return batch;
    }

    public Vector2 toWorld(int screenX, int screenY, Vector2 out) {
        return viewport.unproject(out.set(screenX, screenY));
    }

    /** Text with its top-left corner at (x, y). Call between batch begin and end. */
    public void text(String text, float x, float y, float size, Color colour) {
        style(size, colour);
        font.draw(batch, text, x, y);
    }

    /** Text wrapped to width with its first line's top at y, aligned with {@link Align}. */
    public void textBlock(String text, float x, float y, float width, float size, Color colour, int align) {
        style(size, colour);
        font.draw(batch, text, x, y, width, align, true);
    }

    /** Centred text, wrapped to width. */
    public void centredText(String text, float centreX, float y, float width, float size, Color colour) {
        textBlock(text, centreX - width / 2f, y, width, size, colour, Align.center);
    }

    /** How tall capital letters of this size are, for centring text vertically. */
    public float capHeight(float size) {
        font.getData().setScale(size / Fonts.BASE_SIZE);
        return font.getCapHeight();
    }

    private void style(float size, Color colour) {
        font.getData().setScale(size / Fonts.BASE_SIZE);
        font.setColor(colour);
    }

    @Override
    public void dispose() {
        shapes.dispose();
        batch.dispose();
        font.dispose();
    }
}
