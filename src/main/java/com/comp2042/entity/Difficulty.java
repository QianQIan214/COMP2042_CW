package com.comp2042.entity;

/** Defines the movement and coin rules for each game mode.*/
public enum Difficulty {
    /** Slow mode; wraps at edges and has no obstacles or special coins. */
    EASY (5.0, true, false,false, 0),
    /** Standard speed; wraps at edges and starts with five obstacles. */
    NORMAL (8.5, true, true, true, 5),
    /** Faster mode; board edges are lethal and special coins can appear. */
    HARD (13.0, false, true, true,0),
    /** Fastest mode; board edges are lethal and only standard coins appear. */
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

    /** {@return movement rate in steps per second} */
    public double getSpeed(){
    return speed;
    }

    /** {@return whether the snake can cross an edge and reappear at the opposite edge} */
    public boolean wrapsAtWalls(){
        return wrapsAtWalls;
    }

    /** {@return whether blue coins can appear in this mode} */
    public boolean allowsBlueCoin(){
        return allowsBlueCoin;
    }

    /** {@return whether silver coins can appear in this mode} */
    public boolean allowsSilverCoin(){
        return allowSilverCoin;
    }

    /** {@return number of obstacles placed when a round begins} */
    public int getInitialObstacleCount(){
        return initialObstacleCount;
    }
}
