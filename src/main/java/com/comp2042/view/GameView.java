package com.comp2042.view;

import com.comp2042.entity.Board;
import com.comp2042.entity.Direction;
import com.comp2042.entity.Snake;
import com.comp2042.entity.coins.Coin;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.SnapshotParameters;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Screen;
import javafx.stage.Stage;

import java.awt.Point;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Renders the game grid and the status supplied by the controller. */
public class GameView {
    private static final String SPRITE_DIRECTORY = "resources/views/res/";
    private static final String STYLESHEET = "resources/views/styling.css";
    private static final Color BOARD_COLOR = Color.web("feffe4");
    private static final double STANDARD_CELL_SIZE = 26;
    private static final double SMALL_CELL_SIZE = 10;
    private static final int SMALL_CELL_HEIGHT_THRESHOLD = 50;
    private static final double COIN_INSET = 3;

    private final Board board;
    private final Canvas canvas;
    private final GraphicsContext graphics;
    private final Label gameOverLabel = createLabel("gameOverLabel", "GAME OVER");
    private final Label gameWonLabel = createLabel("gameWonLabel", "YOU WON!");
    private final Label scoreLabel = createLabel("scoreLabel", "Score: 0");
    private final StackPane pauseOverlay = new StackPane();
    private final Label pauseTitle = new Label("PAUSED");
    private int dailyChallengeTarget;
    private Runnable resumeAction = () -> { };
    private Runnable restartAction = () -> { };
    private Runnable returnAction = () -> { };
    private final Scene scene;
    private final double baseCellSize;
    private final double windowedWidth;
    private final double windowedHeight;
    private double scale = 1;

    private final ImageView headSprite = loadSprite("snakehead.png");
    private final ImageView bodySprite = loadSprite("snakebody.png");
    private final ImageView cornerSprite = loadSprite("snaketurnleft.png");
    private final ImageView tailSprite = loadSprite("snaketail.png");
    private final Map<String, Image> coinSprites = new HashMap<>();
    private final SnapshotParameters spriteSnapshot = new SnapshotParameters();

    /**
     * Builds a scene with a canvas sized to the board and labels for the round status.
     *
     * @param board board supplying the dimensions and obstacle positions
     */
    public GameView(Board board) {
        this.board = board;
        baseCellSize = board.getHeight() > SMALL_CELL_HEIGHT_THRESHOLD ? SMALL_CELL_SIZE : STANDARD_CELL_SIZE;
        windowedWidth = board.getWidth() * baseCellSize;
        windowedHeight = board.getHeight() * baseCellSize;
        canvas = new Canvas(windowedWidth, windowedHeight);
        canvas.setId("gameGrid");
        graphics = canvas.getGraphicsContext2D();
        spriteSnapshot.setFill(Color.TRANSPARENT);
        gameOverLabel.setVisible(false);
        gameWonLabel.setVisible(false);
        scoreLabel.setFont(new Font("Arial", 20));

        Button resumeButton = pauseButton("Continue");
        Button restartButton = pauseButton("Restart Challenge / Game");
        Button returnButton = pauseButton("Return to Game Menu");
        resumeButton.setOnAction(event -> resumeAction.run());
        restartButton.setOnAction(event -> restartAction.run());
        returnButton.setOnAction(event -> returnAction.run());
        pauseTitle.setStyle("-fx-font-size: 30px; -fx-text-fill: white; -fx-font-weight: bold;");
        VBox pauseCard = new VBox(18, pauseTitle, resumeButton, restartButton, returnButton);
        pauseCard.setAlignment(Pos.CENTER);
        pauseCard.setPadding(new Insets(30));
        pauseCard.setMaxWidth(420);
        pauseCard.setStyle("-fx-background-color: rgba(30, 30, 30, 0.94); -fx-background-radius: 12;");
        pauseOverlay.getChildren().add(pauseCard);
        pauseOverlay.setStyle("-fx-background-color: rgba(0, 0, 0, 0.48);");
        pauseOverlay.setVisible(false);
        pauseOverlay.setManaged(false);

        StackPane pane = new StackPane(canvas, gameOverLabel, gameWonLabel, scoreLabel, pauseOverlay);
        pane.setFocusTraversable(true);
        pane.setPadding(new Insets(20));
        StackPane.setAlignment(gameOverLabel, Pos.TOP_CENTER);
        StackPane.setAlignment(gameWonLabel, Pos.TOP_CENTER);
        StackPane.setAlignment(scoreLabel, Pos.BOTTOM_CENTER);
        scene = new Scene(pane, 800, 600);
    }

    /** {@return the game scene to attach to a stage} */
    public Scene getScene() {
        return scene;
    }

    /**
     * Displays the round outcome and score supplied by the controller.
     *
     * @param gameOver whether to show the game-over label
     * @param won whether to show the victory label
     * @param score total points to display
     */
    public void showStatus(boolean gameOver, boolean won, int score) {
        gameOverLabel.setVisible(gameOver);
        gameWonLabel.setVisible(won);
        scoreLabel.setText(dailyChallengeTarget > 0
                ? "Daily Challenge: " + score + " / " + dailyChallengeTarget
                : "Score: " + score);
    }

    /**
     * Sets the target shown for a daily challenge round.
     *
     * @param target points required to complete the challenge
     */
    public void setDailyChallengeTarget(int target) {
        dailyChallengeTarget = target;
    }

    /**
     * Supplies the actions used by the pause overlay buttons.
     *
     * @param resume action that resumes the current round
     * @param restart action that resets the current round
     * @param returnToMenu action that returns to the game hub
     */
    public void setPauseActions(Runnable resume, Runnable restart, Runnable returnToMenu) {
        resumeAction = resume;
        restartAction = restart;
        returnAction = returnToMenu;
    }

    /**
     * Shows or hides the in-game pause menu.
     *
     * @param show {@code true} to display the pause menu
     */
    public void showPauseMenu(boolean show) {
        pauseOverlay.setVisible(show);
        pauseOverlay.setManaged(show);
        pauseOverlay.toFront();
    }

    private static Button pauseButton(String text) {
        Button button = new Button(text);
        button.setMaxWidth(Double.MAX_VALUE);
        button.setPrefHeight(48);
        button.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");
        return button;
    }

    /**
     * Changes the display mode and scales the canvas and labels to match.
     *
     * @param fullscreen {@code true} for fullscreen, {@code false} for windowed mode
     * @param stage stage containing the game scene
     */
    public void setFullscreen(boolean fullscreen, Stage stage) {
        stage.setFullScreen(fullscreen);
        var bounds = Screen.getPrimary().getVisualBounds();
        scale = fullscreen ? Math.min(bounds.getWidth() / windowedWidth, bounds.getHeight() / windowedHeight) : 1;
        canvas.setWidth(windowedWidth * scale);
        canvas.setHeight(windowedHeight * scale);
        String statusStyle = fullscreen ? "-fx-font-size: 50;" : "-fx-font-size: 15;";
        gameOverLabel.setStyle(statusStyle);
        gameWonLabel.setStyle(statusStyle);
        scoreLabel.setStyle(fullscreen ? "-fx-font-size: 35;" : "-fx-font-size: 15;");
    }

    /**
     * Redraws the background, coin, snake and obstacles at the current scale.
     *
     * @param coin current coin, which is skipped if its position is absent
     * @param snake snake supplying the piece positions and movement directions
     */
    public void drawGrid(Coin coin, Snake snake) {
        graphics.setFill(BOARD_COLOR);
        graphics.fillRect(0, 0, canvas.getWidth(), canvas.getHeight());
        drawCoin(coin);

        List<Snake.Segment> body = snake.getBody();
        for (int index = 0; index < body.size(); index++) {
            drawBodySegment(body, index);
        }
        drawSprite(headSprite, snake.getHead(), rotation(snake.getDirection()));

        double cellSize = baseCellSize * scale;
        graphics.setFill(Color.BLACK);
        for (Point cell : board.getObstacles()) {
            graphics.fillRect(cell.x * cellSize, cell.y * cellSize, cellSize, cellSize);
        }
    }

    /**
     * Draws the coin within its cell and caches its image for later frames.
     *
     * @param coin coin to draw if it has a position
     */
    private void drawCoin(Coin coin) {
        Point position = coin.getPos();
        if (position == null) {
            return;
        }
        double cellSize = baseCellSize * scale;
        double coinSize = cellSize - COIN_INSET * scale;
        Image image = coinSprites.computeIfAbsent(coin.getSpriteName(), name -> new Image(SPRITE_DIRECTORY + name));
        graphics.drawImage(image, position.x * cellSize, position.y * cellSize, coinSize, coinSize);
    }

    /**
     * Chooses and draws the tail, straight or corner sprite for a segment.
     *
     * @param body body segments ordered from tail toward the head
     * @param index index of the segment to draw
     */
    private void drawBodySegment(List<Snake.Segment> body, int index) {
        Snake.Segment segment = body.get(index);
        Point position = segment.position();
        Direction forward = segment.towardHead();
        if (index == 0) {
            drawSprite(tailSprite, position, rotation(forward));
            return;
        }

        Direction backward = body.get(index - 1).towardHead().opposite();
        if (backward.isHorizontal() == forward.isHorizontal()) {
            drawSprite(bodySprite, position, forward.isHorizontal() ? rotation(Direction.LEFT) : rotation(Direction.UP));
        } else {
            drawSprite(cornerSprite, position, cornerRotation(backward, forward));
        }
    }

    /**
     * Finds the rotation for a corner with two perpendicular arms.
     *
     * @param first direction of one arm away from the corner
     * @param second direction of the other arm away from the corner
     * @return clockwise rotation in degrees for the corner sprite
     */
    private int cornerRotation(Direction first, Direction second) {
        Direction horizontal = first.isHorizontal() ? first : second;
        Direction vertical = first.isHorizontal() ? second : first;
        if (horizontal == Direction.LEFT) {
            return vertical == Direction.UP ? rotation(Direction.RIGHT) : rotation(Direction.UP);
        }
        return vertical == Direction.UP ? rotation(Direction.DOWN) : rotation(Direction.LEFT);
    }

    /**
     * Maps a movement direction to the angle of an upward-facing base sprite.
     *
     * @param direction direction the sprite should face
     * @return clockwise rotation in degrees
     */
    private int rotation(Direction direction) {
        return switch (direction) {
            case UP -> 0;
            case RIGHT -> 90;
            case DOWN -> 180;
            case LEFT -> 270;
        };
    }

    /**
     * Draws a rotated sprite scaled to one board cell.
     *
     * @param sprite image view to rotate and snapshot
     * @param position grid cell in which to draw the sprite
     * @param degrees clockwise rotation in degrees
     */
    private void drawSprite(ImageView sprite, Point position, int degrees) {
        sprite.setRotate(degrees);
        Image image = sprite.snapshot(spriteSnapshot, null);
        double cellSize = baseCellSize * scale;
        graphics.drawImage(image, position.x * cellSize, position.y * cellSize, cellSize, cellSize);
    }

    /**
     * Loads a sprite from the game's image resources.
     *
     * @param name image file name within the sprite directory
     * @return an image view used to rotate and snapshot the sprite
     */
    private static ImageView loadSprite(String name) {
        return new ImageView(new Image(SPRITE_DIRECTORY + name));
    }

    /**
     * Creates a status label and attaches the game's stylesheet.
     *
     * @param id JavaFX node ID used for styling and lookup
     * @param text initial label text
     * @return the configured label
     */
    private static Label createLabel(String id, String text) {
        Label label = new Label(text);
        label.setId(id);
        label.getStylesheets().add(STYLESHEET);
        return label;
    }
}
