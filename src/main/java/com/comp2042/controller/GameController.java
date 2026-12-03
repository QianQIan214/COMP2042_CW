package com.comp2042.controller;

import com.comp2042.entity.Board;
import com.comp2042.entity.Direction;
import com.comp2042.entity.Game;
import com.comp2042.entity.Snake;
import com.comp2042.entity.coins.BlueCoin;
import com.comp2042.entity.coins.Coin;
import com.comp2042.entity.coins.GoldCoin;
import com.comp2042.entity.coins.NormalCoin;
import com.comp2042.entity.coins.RainbowCoin;
import com.comp2042.entity.coins.SilverCoin;
import com.comp2042.view.GameView;
import javafx.animation.Animation;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.scene.input.KeyEvent;
import javafx.stage.Stage;
import javafx.stage.WindowEvent;
import javafx.util.Duration;

import java.awt.Point;
import java.util.Random;

/** Coordinates keyboard input, the game loop and updates to the view. */
public class GameController {
    private static final int COIN_ROLL_RANGE = 12;
    private static final int MIN_SILVER_OBSTACLES = 3;
    private static final int SILVER_OBSTACLE_AREA_DIVISOR = 20;

    private final Board board;
    private final Game game;
    private final GameView gameView;
    private final Stage stage;
    private final Runnable showMainMenu;
    private final Random random = new Random();
    private final Timeline animation = new Timeline(new KeyFrame(Duration.seconds(1), event -> moveSnake()));
    private Snake snake;
    private Coin coin;
    private Direction nextDirection;
    private boolean directionQueued;

    /**
     * Connects an initial round to its scene, registers keyboard input and displays the first frame.
     *
     * @param snake snake in its starting configuration
     * @param coin initial coin, possibly with no position on a full board
     * @param game rules and score for the round
     * @param gameView view used to display the round
     * @param stage window that hosts the game scene
     * @param showMainMenu action that reopens the main menu when the player leaves the round
     */
    public GameController(Snake snake, Coin coin, Game game, GameView gameView, Stage stage, Runnable showMainMenu) {
        this.board = game.getBoard();
        this.snake = snake;
        this.coin = coin;
        this.game = game;
        this.gameView = gameView;
        this.stage = stage;
        this.showMainMenu = showMainMenu;
        nextDirection = snake.getDirection();

        board.addRandomObstacles(
                snake,
                coin.getPos(),
                game.getDifficulty().getInitialObstacleCount()
        );

        game.setWon(coin.getPos() == null);
        animation.setCycleCount(Animation.INDEFINITE);
        animation.setRate(game.getSpeed());
        stage.addEventHandler(WindowEvent.WINDOW_HIDDEN, event -> animation.stop());
        gameView.getScene().setOnKeyPressed(this::handle);
        gameView.drawGrid(coin, snake);
        updateStatus();
    }

    /**
     * Advances one tick, resolves eating and collisions, and updates the game view.
     * A missing position for the next coin marks the round as won.
     */
    private void moveSnake() {
        if (snake.getDead() || game.gameWon()) {
            return;
        }

        snake.move(nextDirection);
        directionQueued = false;

        if (!snake.getDead() && snake.ateCoin(coin)) {
            applyCoinEffect();
            coin = nextCoin();
            game.setWon(coin.getPos() == null);
        }

        if (snake.getDead() || game.gameWon()) {
            animation.stop();
        }
        if (!snake.getDead() || snake.hitSelf()) {
            gameView.drawGrid(coin, snake);
        }
        updateStatus();
    }

    /**
     * Routes a key press to movement, pause, restart, resizing or return to the menu.
     *
     * @param event key press from the game scene
     */
    public void handle(KeyEvent event) {
        switch (event.getCode()) {
            case UP -> queueDirection(Direction.UP);
            case DOWN -> queueDirection(Direction.DOWN);
            case LEFT -> queueDirection(Direction.LEFT);
            case RIGHT -> queueDirection(Direction.RIGHT);
            case P -> animation.stop();
            case TAB -> reset();
            case PLUS -> resize(true);
            case MINUS -> resize(false);
            case ESCAPE -> {
                animation.stop();
                showMainMenu.run();
                stage.close();
            }
            default -> {
                // Other keys have no game action.
            }
        }
    }

    /**
     * Starts or resumes movement and queues at most one non-reversing input per tick.
     *
     * @param direction direction requested by the player
     */
    private void queueDirection(Direction direction) {
        if (snake.getDead() || game.gameWon()) {
            return;
        }
        animation.play();
        if (!directionQueued && !direction.isOpposite(nextDirection)) {
            nextDirection = direction;
            directionQueued = true;
        }
    }

    /**
     * Changes the window display mode and redraws the current frame at the new size.
     *
     * @param fullscreen {@code true} for fullscreen, {@code false} for windowed mode
     */
    private void resize(boolean fullscreen) {
        gameView.setFullscreen(fullscreen, stage);
        gameView.drawGrid(coin, snake);
    }

    /** Clears the round and draws a fresh board that waits for directional input. */
    private void reset() {
        animation.stop();
        animation.jumpTo(Duration.ZERO);
        animation.setRate(game.getSpeed());

        board.clearObstacles();
        snake = new Snake(board, game.wrapsAtWalls());
        coin = new NormalCoin(board.randomFreeCell(snake));

        board.addRandomObstacles(
                snake,
                coin.getPos(),
                game.getDifficulty().getInitialObstacleCount()
        );


        nextDirection = snake.getDirection();
        directionQueued = false;
        game.resetScore();
        game.setWon(coin.getPos() == null);

        gameView.drawGrid(coin, snake);
        updateStatus();
    }

    /** Sends the current outcome and score to the view. */
    private void updateStatus() {
        gameView.showStatus(snake.getDead(), game.gameWon(), game.getScorePoints());
    }

    /** Clears temporary effects, applies the collected coin's effect and adds its points. */
    private void applyCoinEffect() {
        animation.setRate(game.getSpeed());
        snake.ignoreBorders(false);
        if (coin instanceof RainbowCoin rainbow) {
            animation.setRate(game.getSpeed() + rainbow.getSpeedBonus());
        } else if (coin instanceof SilverCoin) {
            int obstacleRange = Math.max(1, board.getWidth() * board.getHeight() / SILVER_OBSTACLE_AREA_DIVISOR);
            board.addRandomObstacles(snake, coin.getPos(), random.nextInt(obstacleRange) + MIN_SILVER_OBSTACLES);
        } else if (coin instanceof BlueCoin) {
            snake.ignoreBorders(true);
        }
        game.addPoints(coin.getPoints());
    }

    /**
     * Selects the next coin type and places it in an available cell.
     *
     * @return the next coin, with a {@code null} position if the board is full
     */
    private Coin nextCoin() {
        Point position = board.randomFreeCell(snake);
        if (position == null || !game.isPowerUp()) {
            return new NormalCoin(position);
        }
        return switch (random.nextInt(COIN_ROLL_RANGE)) {
            case 1 -> new GoldCoin(position);
            case 2 -> new RainbowCoin(position);
            case 3 -> game.getDifficulty().allowsBlueCoin()
                    ?new BlueCoin(position)
                    :new NormalCoin(position);
            case 4 -> game.getDifficulty().allowsSilverCoin()
                    ? new SilverCoin(position)
                    : new NormalCoin(position);
            default -> new NormalCoin(position);
        };
    }
}

