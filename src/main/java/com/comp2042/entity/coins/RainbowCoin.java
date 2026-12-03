package com.comp2042.entity.coins;

import java.awt.Point;

/** Awards five points and temporarily increases the snake's movement rate. */
public final class RainbowCoin extends Coin {
    /**
     * Creates a rainbow coin at the supplied position.
     *
     * @param position board cell for the coin, or {@code null} if unplaced
     */
    public RainbowCoin(Point position) {
        super(position, 5, "rainbowcoin.png");
    }

    /** {@return the extra movement steps per second while the coin effect is active} */
    public double getSpeedBonus() {
        return 5;
    }
}

