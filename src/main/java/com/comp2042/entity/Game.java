package com.comp2042.entity;

/** Holds the rules and score of a game round. */
public class Game {
    private final Board board;
    private final Difficulty difficulty;
    private final boolean powerUp;
    private boolean won;
    private int scorePoints;

    /**
     * Creates a game with a board, a difficulty and a coin rule.
     *
     * @param board board shared by the game model and view
     * @param powerUp whether subsequent coins can have special types
     * @param difficulty initial speed and wall behavior
     */
    public Game(Board board, boolean powerUp, Difficulty difficulty) {
        this.board = board;
        this.powerUp = powerUp;
        this.difficulty = difficulty;
    }

    /** {@return the board used by this game} */
    public Board getBoard() {
        return board;
    }

    /** {@return {@code true} if the current round has been marked as won} */
    public boolean gameWon() {
        return won;
    }

    /**
     * Records the outcome determined by the controller.
     *
     * @param won whether the round has been won
     */
    public void setWon(boolean won) {
        this.won = won;
    }

    /** Clears the displayed score when starting another round. */
    public void resetScore() {
        scorePoints = 0;
    }

    /**
     * Adds the value of a collected coin to the displayed score.
     *
     * @param points coin value to add
     */
    public void addPoints(int points) {
        scorePoints += points;
    }

    /** {@return the current displayed score in points} */
    public int getScorePoints() {
        return scorePoints;
    }

    /** {@return {@code true} if special coin types can spawn} */
    public boolean isPowerUp() {
        return powerUp;
    }

    /** {@return the base movement rate in steps per second before coin effects} */
    public double getSpeed() {
        return difficulty.getSpeed();
    }

    /** {@return {@code true} if the selected difficulty normally allows edge wrapping} */
    public boolean wrapsAtWalls() {
        return difficulty.wrapsAtWalls();
    }

    /** {@return the difficulty rules selected for this round} */
    public Difficulty getDifficulty(){
        return difficulty;
    }
}
