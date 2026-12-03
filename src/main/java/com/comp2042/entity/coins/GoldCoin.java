package com.comp2042.entity.coins;

import java.awt.Point;

/** Awards fifteen points when collected. */
public final class GoldCoin extends Coin {
    /**
     * Creates a gold coin at the supplied position.
     *
     * @param position board cell for the coin, or {@code null} if unplaced
     */
    public GoldCoin(Point position) {
        super(position, 15, "goldcoin.png");
    }
}

