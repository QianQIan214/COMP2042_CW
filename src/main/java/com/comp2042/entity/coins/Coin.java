package com.comp2042.entity.coins;

import java.awt.Point;

/** Shared position, score and sprite name for all coin types. */
public abstract class Coin {
    private final Point position;
    private final int points;
    private final String spriteName;

    /**
     * Initializes a coin with its placement, point value and sprite name.
     *
     * @param position cell for the coin, or {@code null} when there is no available cell
     * @param points points awarded when the coin is collected
     * @param spriteName image file name within the game's sprite directory
     */
    protected Coin(Point position, int points, String spriteName) {
        this.position = position == null ? null : new Point(position);
        this.points = points;
        this.spriteName = spriteName;
    }

    /** {@return a copy of the coin's position, or {@code null} if the coin is unplaced} */
    public Point getPos() {
        return position == null ? null : new Point(position);
    }

    /** {@return the points awarded when this coin is collected} */
    public int getPoints() {
        return points;
    }

    /** {@return the coin sprite's file name within the game's sprite directory} */
    public String getSpriteName() {
        return spriteName;
    }
}

