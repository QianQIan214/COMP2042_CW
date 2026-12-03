package com.comp2042.entity.coins;

import java.awt.Point;

/** Awards five points and temporarily allows the snake to wrap across walls. */
public final class BlueCoin extends Coin {
    /**
     * Creates a blue coin at the supplied position.
     *
     * @param position board cell for the coin, or {@code null} if unplaced
     */
    public BlueCoin(Point position) {
        super(position, 5, "bluecoin.png");
    }
}