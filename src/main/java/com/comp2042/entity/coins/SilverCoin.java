package com.comp2042.entity.coins;

import java.awt.Point;

/** Awards five points and triggers obstacle placement when collected. */
public final class SilverCoin extends Coin {
    public SilverCoin(Point position) {
        super(position, 5, "silvercoin.png");
    }
}