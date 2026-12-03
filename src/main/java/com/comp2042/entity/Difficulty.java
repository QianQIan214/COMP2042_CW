package com.comp2042.entity;

/** Game difficulty: base movement speed and whether the snake wraps at walls.*/
public enum Difficulty {
    EASY (8.5, true),
    NORMAL (8.5, false),
    HARD (13, false);

    private final double speed;
    private final boolean wrapsAtWalls;

    /**
     * Defines one combination of movement speed and wall behavior.
     * @param speed base movement steps per second
     * @param wrapsAtWalls whether the snake can normally cross an edge
     */
    Difficulty (double speed, boolean wrapsAtWalls){
        this.speed = speed;
        this.wrapsAtWalls = wrapsAtWalls;
    }

    /**
     * @return the base movement rate in steps per second
     */
    public double getSpeed(){
        return speed;
    }

    /**
     * @return {@code true} if movement normally wraps across edges
     */
    public boolean wrapsAtWalls(){
        return wrapsAtWalls;
    }
}
