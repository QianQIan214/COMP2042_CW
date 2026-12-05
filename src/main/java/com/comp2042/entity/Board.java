package com.comp2042.entity;

import java.awt.Point;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;

/** Manages grid bounds, obstacle positions and the cells available for placement. */
public final class Board {
    private final int width;
    private final int height;
    private final Obstacle obstacles = new Obstacle();
    private Random random;

    /**
     * Creates an empty board with room for the two-cell starting snake.
     *
     * @param width number of columns
     * @param height number of rows
     * @throws IllegalArgumentException if the width is less than two or the height is less than one
     */
    public Board(int width, int height) {
        this(width, height, new Random());
    }

    /**
     * Creates a board using a supplied random source, such as a date-based daily seed.
     *
     * @param width number of columns
     * @param height number of rows
     * @param random random source used to choose free cells
     */
    public Board(int width, int height, Random random) {
        if (width < Snake.INIT_WIDTH || height < Snake.INIT_HEIGHT) {
            throw new IllegalArgumentException("The board must have room for the two-cell starting snake");
        }
        this.width = width;
        this.height = height;
        this.random = random;
    }

    /**
     * Replaces the random source so a round can restart from its original daily seed.
     *
     * @param random random source used for future random placement
     */
    public void setRandom(Random random) {
        this.random = random;
    }

    /** {@return the number of columns} */
    public int getWidth() {
        return width;
    }

    /** {@return the number of rows} */
    public int getHeight() {
        return height;
    }

    /**
     * Checks whether both coordinates are within the board's zero-based bounds.
     *
     * @param position grid cell to check
     * @return {@code true} if the cell is on the board
     */
    public boolean contains(Point position) {
        return position.x >= 0 && position.x < width && position.y >= 0 && position.y < height;
    }

    /**
     * Wraps each coordinate across the corresponding edge of the board.
     *
     * @param position grid coordinates before wrapping
     * @return a new point inside the board
     */
    public Point wrap(Point position) {
        return new Point(Math.floorMod(position.x, width), Math.floorMod(position.y, height));
    }

    /**
     * Checks whether an obstacle occupies the given cell.
     *
     * @param position grid cell to check
     * @return {@code true} if the cell contains an obstacle
     */
    public boolean isObstacle(Point position) {
        return obstacles.contains(position);
    }

    /** {@return {@code true} if the board contains at least one obstacle} */
    public boolean hasObstacles() {
        return obstacles.size() != 0;
    }

    /** {@return an unmodifiable list of copied obstacle positions in placement order} */
    public List<Point> getObstacles() {
        return obstacles.snapshot();
    }

    /**
     * Places an obstacle in a valid cell if the cell is obstacle-free and capacity remains.
     * Callers that need to avoid the snake or a coin can first use {@link #freeCells}.
     *
     * @param position grid cell in which to place the obstacle
     * @return {@code true} if an obstacle was added
     */
    public boolean addObstacle(Point position) {
        return contains(position) && obstacles.add(position);
    }

    /** Removes all obstacles before a new round. */
    public void clearObstacles() {
        obstacles.clear();
    }

    /**
     * Lists the cells available for placing a coin or an obstacle.
     *
     * @param snake snake whose head and body are excluded
     * @param reservedPosition additional cell to exclude, or {@code null} if none is reserved
     * @return a mutable list of available cells in row-major order
     */
    public List<Point> freeCells(Snake snake, Point reservedPosition) {
        Set<Point> occupied = new HashSet<>();
        for (Snake.Segment segment : snake.getBody()) {
            occupied.add(segment.position());
        }
        occupied.add(snake.getHead());
        if (reservedPosition != null) {
            occupied.add(reservedPosition);
        }
        List<Point> freeCells = new ArrayList<>();
        for (int row = 0; row < height; row++) {
            for (int column = 0; column < width; column++) {
                Point cell = new Point(column, row);
                if (!isObstacle(cell) && !occupied.contains(cell)) {
                    freeCells.add(cell);
                }
            }
        }
        return freeCells;
    }

    /**
     * Chooses a random cell for the next coin.
     *
     * @param snake snake whose occupied cells must be avoided
     * @return an available cell, or {@code null} if no cell remains
     */
    public Point randomFreeCell(Snake snake) {
        List<Point> freeCells = freeCells(snake, null);
        return freeCells.isEmpty() ? null : freeCells.get(random.nextInt(freeCells.size()));
    }

    /**
     * Places obstacles in distinct random cells, up to the available space and obstacle limit.
     *
     * @param snake snake whose occupied cells must be avoided
     * @param reservedPosition additional cell to protect, or {@code null} if none is reserved
     * @param amount maximum number of new obstacles to place
     */
    public void addRandomObstacles(Snake snake, Point reservedPosition, int amount) {
        int count = Math.min(amount, obstacles.remainingCapacity());
        if (count <= 0) {
            return;
        }
        List<Point> available = freeCells(snake, reservedPosition);
        for (int placed = 0; placed < count && !available.isEmpty(); placed++) {
            addObstacle(available.remove(random.nextInt(available.size())));
        }
    }

    /**
     * Returns the default object representation.
     *
     * @return this board's class name and identity hash
     */
    @Override
    public String toString() {
        return super.toString();
    }
}
