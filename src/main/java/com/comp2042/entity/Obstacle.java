package com.comp2042.entity;

import java.awt.Point;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/** Stores distinct obstacle positions for a board.*/
final class Obstacle{
        private static final int MAX_OBSTACLES = 50;
        private final Set<Point> positions = new LinkedHashSet<>();

        /** Creates an empty obstacle collection. */
        Obstacle(){
        }

    /**
     * Stores a copy of a new obstacle position if capacity remains.
     *
     * @param position validated grid cell to store
     * @return {@code true} if the position was added
     */

    boolean add(Point position){
        return remainingCapacity ()> 0 && positions.add(new Point (position));
    }

    /**
     * Checks for an obstacle at the given position.
     *
     * @param position grid cell to look up
     * @return {@code true} if the position is stored.
     */

    boolean contains (Point position){
        return positions.contains(position);
    }

    /** {@return the number of additional obstacles the collection can hode}*/
    int remainingCapacity(){
        return MAX_OBSTACLES - positions.size();
    }

    /**{@return an unmodifiable list of copied positions in placement order}*/
    List<Point> snapshot(){
        return positions.stream().map(Point::new).toList();
    }
    /**Removes all stored obstacles.*/
    void clear(){
        positions.clear();
    }

    int size() {
        return positions.size();
    }

}
