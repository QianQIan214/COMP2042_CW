package com.comp2042.entity.coins;

import java.awt.Point;

/** Represents the standard red coin worth five points. */
public final class NormalCoin extends Coin {
    /**
     * Creates a standard coin or represents the absence of a free placement cell.
     *
     * @param position board cell for the coin, or {@code null} if unplaced
     */
    public NormalCoin(Point position) {
        super(position, 5, "redcoin.png");
    }
}
