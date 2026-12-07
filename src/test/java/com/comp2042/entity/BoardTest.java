package com.comp2042.entity;

import org.junit.jupiter.api.Test;

import java.awt.Point;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class BoardTest {
    @Test
    void wrapsNegativeXToLastColumn() {
        Board board = new Board(8, 6);

        assertEquals(new Point(7, 3), board.wrap(new Point(-1, 3)));
    }

    @Test
    void rejectsBoardTooNarrowForStartingSnake() {
        assertThrows(IllegalArgumentException.class, () -> new Board(1, 6));
    }

    @Test
    void freeCellsExcludeSnakeObstacleAndReservedCell() {
        Board board = new Board(8, 6);
        Snake snake = new Snake(board, true);
        Point obstacle = new Point(0, 0);
        Point reserved = new Point(1, 1);

        assertTrue(board.addObstacle(obstacle));
        List<Point> freeCells = board.freeCells(snake, reserved);

        assertFalse(freeCells.contains(snake.getHead()));
        assertFalse(freeCells.contains(new Point(5, 3))); // starting snake's body
        assertFalse(freeCells.contains(obstacle));
        assertFalse(freeCells.contains(reserved));
    }
}