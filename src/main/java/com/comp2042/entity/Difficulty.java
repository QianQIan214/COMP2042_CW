package com.comp2042.entity;

/** Defines the movement and coin rules for each game mode.*/
public enum Difficulty {
    EASY (5.0, true, false,false, 0),
    NORMAL (8.5, true, true, false, 5),
    HARD (13.0, false, true, true,0),
    SPEED(16.0, false, false, false, 0);

    private final double speed;
    private final boolean wrapsAtWalls;
    private final boolean allowsBlueCoin;
    private final boolean allowSilverCoin;
    private final int initialObstacleCount;

    Difficulty(
            double speed,
            boolean wrapsAtWalls,
            boolean allowsBlueCoin,
            boolean allowsSilverCoin,
            int initialObstacleCount
    ){
        this.speed = speed;
        this.wrapsAtWalls = wrapsAtWalls;
        this.allowsBlueCoin = allowsBlueCoin;
        this.allowSilverCoin = allowsSilverCoin;
        this.initialObstacleCount = initialObstacleCount;
    }

    public double getSpeed(){
    return speed;
    }

    public boolean wrapsAtWalls(){
        return wrapsAtWalls;
    }

    public boolean allowsBlueCoin(){
        return allowsBlueCoin;
    }

    public boolean allowsSilverCoin(){
        return allowSilverCoin;
    }

    public int getInitialObstacleCount(){
        return initialObstacleCount;
    }
}
