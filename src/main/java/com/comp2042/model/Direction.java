package com.comp2042.model;

public enum Direction {
    UP, DOWN, RIGHT, LEFT;

    public boolean isOpposite (Direction other){
        return (this == UP && other == DOWN)
                || (this == DOWN && other == UP)
                || (this == RIGHT && other == LEFT)
                || (this == LEFT && other == RIGHT);
    }
}
