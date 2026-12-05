package com.comp2042.controller;

import com.comp2042.app.Main;
import com.comp2042.entity.Board;
import com.comp2042.entity.Difficulty;
import com.comp2042.entity.Game;
import com.comp2042.entity.Snake;
import com.comp2042.entity.coins.Coin;
import com.comp2042.entity.coins.NormalCoin;
import com.comp2042.service.SoundManager;
import com.comp2042.service.DailyChallengeStore;
import com.comp2042.view.GameView;
import com.comp2042.view.ViewManager;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.stage.Stage;
import javafx.fxml.FXML;

import java.time.LocalDate;
import java.util.Random;

/** Starts a game from the JavaFX main menu. */
/** Handles navigation, settings and game creation from the menu pages. */
public class MainMenuController {
    private static final int BOARD_WIDTH = 20;
    private static final int BOARD_HEIGHT = 20;
    private static final boolean POWER_UP = true;

    private final ViewManager viewManager = Main.getViewManager();
    @FXML
    private Button soundToggleButton;
    @FXML
    private Label challengeDateLabel;
    @FXML
    private Label challengeBestLabel;

    /** Creates the controller used by the menu and information pages. */
    public MainMenuController() {
    }

    @FXML
    /** Refreshes the sound setting and today's challenge details after loading. */
    private void initialize() {
        updateSoundToggleText();
        if (challengeDateLabel != null && challengeBestLabel != null) {
            LocalDate today = LocalDate.now();
            challengeDateLabel.setText("Today's challenge: " + today);
            challengeBestLabel.setText("Your best today: " + DailyChallengeStore.getBestScore(today));
        }
    }

    @FXML
    /** Toggles sound effects and updates the setting button. */
    private void handleToggleSound() {
        SoundManager.toggleSound();
        updateSoundToggleText();
    }

    /** Updates the sound button text to match the saved preference. */
    private void updateSoundToggleText() {
        if (soundToggleButton != null) {
            soundToggleButton.setText("Sound: " + (SoundManager.isSoundEnabled() ? "ON" : "OFF"));
        }
    }

    /** Opens the mode selection page.*/
    @FXML
    /** Opens the mode selection page from the start page. */
    private void handleStart(){
        viewManager.showHubMenu();
    }

    @FXML
    /** Starts a round in Easy mode. */
    private void selectEasy(){
        startGame(Difficulty.EASY);
    }

    @FXML
    /** Starts a round in Normal mode. */
    private void selectNormal(){
        startGame(Difficulty.NORMAL);
    }

    @FXML
    /** Starts a round in Hard mode. */
    private void selectHard(){
        startGame(Difficulty.HARD);
    }

    @FXML
    /** Starts a round in Speed mode. */
    private void selectSpeed(){
        startGame(Difficulty.SPEED);
    }

    @FXML
    /** Opens the difficulty selection page. */
    private void handleDifficulty(){
        viewManager.showDifficultyMenu();
    }

    @FXML
    /** Opens the high-score page. */
    private void handleHighScores(){
        viewManager.showHighScores();
    }

    @FXML
    /** Opens the gameplay instructions page. */
    private void handleInstructions(){
        viewManager.showInstructions();
    }

    @FXML
    /** Opens today's challenge information page. */
    private void handleDailyChallenge(){
        viewManager.showDailyChallenge();
    }

    @FXML
    /** Opens the sound settings page. */
    private void handleSettings() {
        viewManager.showSettings();
    }

    @FXML
    /** Returns to the initial start page. */
    private void handleHome(){
        viewManager.showMainMenu();
    }

    @FXML
    /** Starts today's challenge with a repeatable board and coin sequence. */
    private void handleStartDailyChallenge() {
        LocalDate today = LocalDate.now();
        Random dailyRandom = new Random(today.toEpochDay());
        startGame(Difficulty.NORMAL, dailyRandom, today);
    }

    @FXML
    /** Returns to the feature hub. */
    private void handleHub(){
        viewManager.showHubMenu();
    }

    /**
     * Starts a regular game with the selected difficulty.
     *
     * @param difficulty rules used for the new round
     */
    public void startGame(Difficulty difficulty) {
        startGame(difficulty, new Random(), null);
    }

    /** Creates the board, model, view and controller for a regular or daily round. */
    private void startGame(Difficulty difficulty, Random random, LocalDate dailyChallengeDate) {
        Stage gameStage = viewManager.createGameStage();
        Stage menuStage = viewManager.getPrimaryStage();

        Board board = dailyChallengeDate == null
                ? new Board(BOARD_WIDTH, BOARD_HEIGHT)
                : new Board(BOARD_WIDTH, BOARD_HEIGHT, random);
        Game game = new Game(board, POWER_UP, difficulty);
        Snake snake = new Snake(board, game.wrapsAtWalls());
        Coin coin = new NormalCoin(board.randomFreeCell(snake));
        GameView gameView = new GameView(board);
        if (dailyChallengeDate != null) {
            gameView
                    .setDailyChallengeTarget(DailyChallengeStore.TARGET_SCORE);
        }

        new GameController(
                snake,
                coin,
                game,
                gameView,
                gameStage,
                viewManager::showHubMenu,
                viewManager::showDifficultyMenu,
                random,
                dailyChallengeDate
        );

        gameStage.setScene(gameView.getScene());
        gameStage.setOnShown(event -> gameView.getScene().getRoot().requestFocus());
        menuStage.hide();
        gameStage.show();
    }
}
