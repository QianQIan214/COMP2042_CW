package com.comp2042.entity;

import java.awt.Point;

/** A one-cell movement on the board. */
public enum Direction {
    /** Moves one row up. */
    UP(0, -1),
    /** Moves one column right. */
    RIGHT(1, 0),
    /** Moves one row down. */
    DOWN(0, 1),
    /** Moves one column left. */
    LEFT(-1, 0);

    private final int dx;
    private final int dy;

    /**
     * Defines the coordinate offsets for one step.
     *
     * @param dx change in column
     * @param dy change in row
     */
    Direction(int dx, int dy) {
        this.dx = dx;
        this.dy = dy;
    }

    /**
     * Computes the next coordinates before any boundary or collision checks.
     *
     * @param position starting cell
     * @return a new point one step from the starting cell
     */
    public Point stepFrom(Point position) {
        return new Point(position.x + dx, position.y + dy);
    }

    /**
     * Checks whether another direction reverses this one.
     *
     * @param other direction to compare
     * @return {@code true} if the directions are opposite
     */
    public boolean isOpposite(Direction other) {
        return opposite() == other;
    }

    /** {@return the direction that reverses this one} */
    public Direction opposite() {
        return switch (this) {
            case UP -> DOWN;
            case RIGHT -> LEFT;
            case DOWN -> UP;
            case LEFT -> RIGHT;
        };
    }

    /** {@return {@code true} if this direction changes the column} */
    public boolean isHorizontal() {
        return dx != 0;
    }
}
