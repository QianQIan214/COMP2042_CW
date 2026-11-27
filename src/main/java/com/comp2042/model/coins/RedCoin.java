package com.comp2042.model.coins;

import com.comp2042.model.Obstacle;
import com.comp2042.model.Snake;
import javafx.scene.image.Image;

/** A standard red coin worth five points. */
public class RedCoin extends Coin {
    private final Image image = new Image("resources/views/res/redcoin.png");

    public RedCoin(int x, int y, Snake snake, Obstacle obstacle) {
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
