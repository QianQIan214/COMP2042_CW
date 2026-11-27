package com.comp2042.model.coins;

import com.comp2042.model.Obstacle;
import com.comp2042.model.Snake;
import javafx.scene.image.Image;

/** A silver power-up coin worth five points. */
public class SilverCoin extends Coin {
    private final Image image = new Image("resources/views/res/silvercoin.png");

    public SilverCoin(int x, int y, Snake snake, Obstacle obstacle) {
        super(x, y, snake, obstacle);
    }

    @Override
    public int getPoints() {
        return 5;
    }

    @Override
    public Image getImage() {
        return image;
    }
}
