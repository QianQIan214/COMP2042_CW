package com.comp2042.model.coins;

import com.comp2042.model.Obstacle;
import com.comp2042.model.Snake;
import javafx.scene.image.Image;

/** A gold coin worth fifteen points. */
public class GoldCoin extends Coin {
    private final Image image = new Image("resources/views/res/goldcoin.png");

    public GoldCoin(int x, int y, Snake snake, Obstacle obstacle) {
        super(x, y, snake, obstacle);
    }

    @Override
    public int getPoints() {
        return 15;
    }

    @Override
    public Image getImage() {
        return image;
    }
}
