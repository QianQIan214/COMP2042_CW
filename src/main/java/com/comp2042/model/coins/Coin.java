package com.comp2042.model.coins;

import com.comp2042.model.Obstacle;
import com.comp2042.model.Snake;
import javafx.scene.image.Image;

import java.awt.Point;
import java.util.Random;

/**
 * Common state and behavior shared by every collectible coin.
 */
public abstract class Coin {
    private final Point pos;

    protected Coin(int x, int y, Snake snake, Obstacle obstacle) {
        Random random = new Random();
        Point candidate;
        do {
            candidate = new Point(random.nextInt(x), random.nextInt(y));
        } while (snake.getHead().equals(candidate)
                || snake.getBody().contains(candidate)
                || obstacle.getObstacles().contains(candidate));
        pos = candidate;
    }

    public Point getPos() {
        return new Point(pos);
    }

    /** Returns the score awarded when this coin is collected. */
    public abstract int getPoints();

    /** Returns the image used to draw this coin. */
    public abstract Image getImage();
}
