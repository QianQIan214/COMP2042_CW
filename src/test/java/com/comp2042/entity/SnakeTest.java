package com.comp2042.entity;

import com.comp2042.entity.coins.NormalCoin;
import org.junit.jupiter.api.Test;

import java.awt.Point;

import static org.junit.jupiter.api.Assertions.*;

class SnakeTest {
    @Test
    void diesWhenItHitsWallInNonWrappingMode() {
        Snake snake = new Snake(new Board(2, 1), false);

        snake.move(Direction.LEFT);

        assertTrue(snake.getDead());
        assertEquals(new Point(0, 0), snake.getHead());
    }

    @Test
    void wrapsAcrossWallInWrappingMode() {
        Snake snake = new Snake(new Board(2, 1), true);

        snake.move(Direction.LEFT);
        snake.ateCoin(new NormalCoin(null));

        assertFalse(snake.getDead());
        assertEquals(new Point(1, 0), snake.getHead());
        assertFalse(snake.hitSelf());
    }

    @Test
    void diesWhenItHitsAnObstacle() {
        Board board = new Board(8, 6);
        board.addObstacle(new Point(3, 3));
        Snake snake = new Snake(board, true);

        snake.move(Direction.LEFT);

        assertTrue(snake.getDead());
        assertEquals(new Point(4, 3), snake.getHead());
    }
}