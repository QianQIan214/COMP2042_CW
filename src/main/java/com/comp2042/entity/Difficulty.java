package com.comp2042.entity;

/** Defines the movement and coin rules for each game mode.*/
public enum Difficulty {
    EASY (5.0, true, false,false, 0),
    NORMAL (8.5, true, true, true, 5),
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

    /** {@return the base movement rate in steps per second} */
    public double getSpeed(){
    return speed;
    }

    /** {@return {@code true} if this mode lets the snake cross board edges} */
    public boolean wrapsAtWalls(){
        return wrapsAtWalls;
    }

    /** {@return {@code true} if blue coins can spawn in this mode} */
    public boolean allowsBlueCoin(){
        return allowsBlueCoin;
    }

    /** {@return {@code true} if silver coins can spawn in this mode} */
    public boolean allowsSilverCoin(){
        return allowSilverCoin;
    }

    /** {@return the number of obstacles placed when a round begins} */
    public int getInitialObstacleCount(){
        return initialObstacleCount;
    }
}
