package com.mygdx.tetris;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer.ShapeType;
import com.mygdx.tetris.ui.Canvas;
import com.mygdx.tetris.ui.Fonts;
import com.mygdx.tetris.ui.Palette;

/** Draws the board, the falling piece and where it will land, and the side panel's next piece and numbers. */
class BoardPainter {
    private static final float NEXT_CELL = 24f;
    private static final Color BOARD = new Color(0.08f, 0.09f, 0.16f, 1f);
    private static final Color SIDES = new Color(0.05f, 0.06f, 0.12f, 1f);
    private static final Color GRID = new Color(0.11f, 0.12f, 0.2f, 1f);
    private static final Color GUIDE = new Color();

    void draw(Canvas canvas, PlayLayout layout, Board board, int best, boolean landingGuide) {
        ShapeRenderer shapes = canvas.shapes();
        shapes.begin(ShapeType.Filled);
        shapes.setColor(SIDES);
        shapes.rect(0, 0, layout.width, layout.height);
        shapes.setColor(BOARD);
        shapes.rect(layout.board.x, layout.board.y, layout.board.width, layout.board.height);
        drawGrid(shapes, layout);
        drawSettled(shapes, layout, board);
        if (landingGuide && !board.isGameOver()) {
            drawPiece(shapes, layout, board.getPiece(), board.landingRow(), board.getPieceCol(), 0.28f);
        }
        drawPiece(shapes, layout, board.getPiece(), board.getPieceRow(), board.getPieceCol(), 1f);
        drawNext(shapes, layout, board.getNextPiece());
        shapes.end();
        drawNumbers(canvas, layout, board, best);
    }

    private static void drawGrid(ShapeRenderer shapes, PlayLayout layout) {
        shapes.setColor(GRID);
        for (int col = 1; col < Board.COLS; col++) {
            shapes.rect(layout.board.x + col * PlayLayout.CELL - 0.5f, layout.board.y, 1f, layout.board.height);
        }
    }

    private static void drawSettled(ShapeRenderer shapes, PlayLayout layout, Board board) {
        for (int row = 0; row < Board.ROWS; row++) {
            for (int col = 0; col < Board.COLS; col++) {
                if (board.cell(row, col) != 0) {
                    cell(shapes, layout, board.cell(row, col), row, col, 1f);
                }
            }
        }
    }

    private static void drawPiece(ShapeRenderer shapes, PlayLayout layout, int[][] piece, int row, int col, float alpha) {
        for (int i = 0; i < piece.length; i++) {
            for (int j = 0; j < piece[i].length; j++) {
                if (piece[i][j] != 0) {
                    cell(shapes, layout, piece[i][j], row + i, col + j, alpha);
                }
            }
        }
    }

    private static void cell(ShapeRenderer shapes, PlayLayout layout, int id, int row, int col, float alpha) {
        float size = PlayLayout.CELL;
        float x = layout.board.x + col * size;
        float y = layout.board.y + (Board.ROWS - 1 - row) * size;
        shapes.setColor(GUIDE.set(SquareColors.getColorByID(id)).mul(1f, 1f, 1f, alpha));
        shapes.rect(x + 1, y + 1, size - 2, size - 2);
    }

    private static void drawNext(ShapeRenderer shapes, PlayLayout layout, int[][] next) {
        float top = layout.board.y + PlayLayout.BOARD_HEIGHT - 150f;
        for (int i = 0; i < next.length; i++) {
            for (int j = 0; j < next[i].length; j++) {
                if (next[i][j] != 0) {
                    shapes.setColor(SquareColors.getColorByID(next[i][j]));
                    shapes.rect(layout.panelX() + 10 + j * NEXT_CELL + 1, top - (i + 1) * NEXT_CELL + 1,
                        NEXT_CELL - 2, NEXT_CELL - 2);
                }
            }
        }
    }

    private static void drawNumbers(Canvas canvas, PlayLayout layout, Board board, int best) {
        float x = layout.panelX();
        float top = layout.board.y + PlayLayout.BOARD_HEIGHT;
        canvas.batch().begin();
        canvas.text("Next", x, top - 100f, Fonts.BODY, Palette.SOFT_TEXT);
        stat(canvas, x, top - 280f, "Score", board.getScore());
        stat(canvas, x, top - 370f, "Level", board.getLevel());
        stat(canvas, x, top - 460f, "Lines", board.getLines());
        stat(canvas, x, top - 550f, "Best", Math.max(best, board.getScore()));
        canvas.batch().end();
    }

    private static void stat(Canvas canvas, float x, float y, String name, int value) {
        canvas.text(name, x, y, Fonts.SMALL, Palette.SOFT_TEXT);
        canvas.text(String.valueOf(value), x, y - 26f, Fonts.HEADING, Palette.TEXT);
    }
}
