package com.comp2042.entity;

import com.comp2042.entity.coins.Coin;
import java.awt.Point;
import java.util.ArrayList;
import java.util.List;

/** The snake's position, direction, body and collision rules. */
public class Snake {
    /** Number of columns occupied by the initial snake. */
    public static final int INIT_WIDTH = 2;
    /** Number of rows occupied by the initial snake. */
    public static final int INIT_HEIGHT = 1;
    /**
     * A body cell and the actual movement from that cell toward the head.
     *
     * @param x zero-based column of the segment
     * @param y zero-based row of the segment
     * @param towardHead direction taken toward the next segment, including across an edge
     */
    public record Segment(int x, int y, Direction towardHead) {
        /** {@return a new point for this segment's position} */
        public Point position() {
            return new Point(x, y);
        }

        /**
         * Compares this segment's coordinates with a grid cell.
         *
         * @param position cell to compare
         * @return {@code true} if both coordinates match
         */
        private boolean isAt(Point position) {
            return x == position.x && y == position.y;
        }
    }

    private final Board board;
    private final boolean wrapsAtWalls;
    private Point head;
    private final ArrayList<Segment> body = new ArrayList<>();
    private Direction direction = Direction.LEFT;
    private boolean ignoresWalls;
    private boolean dead;

    /**
     * Creates a two-cell snake near the center of the board, facing left.
     *
     * @param board board used to check walls and obstacles
     * @param wrapsAtWalls whether the snake can normally cross a board edge
     */
    public Snake(Board board, boolean wrapsAtWalls) {
        this.board = board;
        this.wrapsAtWalls = wrapsAtWalls;
        int startColumn = Math.min(board.getWidth() / 2, board.getWidth() - 2);
        head = new Point(startColumn, board.getHeight() / 2);
        body.add(new Segment(head.x + 1, head.y, direction));
    }

    /**
     * Attempts one move, wrapping when permitted and checking the destination for collisions.
     * After a surviving move, {@link #ateCoin} finalizes whether the old tail is kept.
     *
     * @param nextDirection direction in which to move the head
     */
    public void move(Direction nextDirection) {
        if (dead) {
            return;
        }

        Point target = nextDirection.stepFrom(head);
        boolean crossesWall = !board.contains(target);
        if (crossesWall && !ignoresWalls && !wrapsAtWalls) {
            dead = true;
            return;
        }
        Point destination = crossesWall ? board.wrap(target) : target;
        if (board.isObstacle(destination) || head.equals(destination)) {
            dead = true;
            return;
        }

        // A coin never occupies the tail, so entering that cell also moves the tail away.
        dead = body.subList(1, body.size()).stream().anyMatch(segment -> segment.isAt(destination));
        body.add(new Segment(head.x, head.y, nextDirection));
        head = destination;
        direction = nextDirection;
    }

    /**
     * Finalizes the body length after a surviving move. The old tail is kept when a coin
     * is collected and removed otherwise. Call this once after the move.
     *
     * @param coin current coin in the round
     * @return {@code true} if the head reached the coin
     */
    public boolean ateCoin(Coin coin) {
        boolean ateCoin = head.equals(coin.getPos());
        if (!ateCoin) {
            body.removeFirst();
        }
        return ateCoin;
    }

    /** {@return {@code true} if the head currently overlaps a body segment} */
    public boolean hitSelf() {
        return body.stream().anyMatch(segment -> segment.isAt(head));
    }

    /** {@return an unmodifiable snapshot from the tail to the segment next to the head} */
    public List<Segment> getBody() {
        return List.copyOf(body);
    }

    /** {@return a copy of the head's grid position} */
    public Point getHead() {
        return new Point(head);
    }

    /** {@return the last movement direction, or the initial left direction before moving} */
    public Direction getDirection() {
        return direction;
    }

    /** {@return {@code true} if a collision ended the snake's movement} */
    public boolean getDead() {
        return dead;
    }

    /**
     * Applies or clears the blue coin's temporary wall override.
     *
     * @param ignoreBorders whether edge wrapping is allowed in addition to the base wall rule
     */
    public void ignoreBorders(boolean ignoreBorders) {
        ignoresWalls = ignoreBorders;
    }
}
