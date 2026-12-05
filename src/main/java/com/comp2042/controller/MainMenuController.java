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

    /** Refreshes settings and daily-challenge labels after FXML loading. */
    @FXML
    private void initialize() {
        updateSoundToggleText();
        if (challengeDateLabel != null && challengeBestLabel != null) {
            LocalDate today = LocalDate.now();
            challengeDateLabel.setText("Today's challenge: " + today);
            challengeBestLabel.setText("Your best today: " + DailyChallengeStore.getBestScore(today));
        }
    }

    /** Toggles the saved sound preference and refreshes its button label. */
    @FXML
    private void handleToggleSound() {
        SoundManager.toggleSound();
        updateSoundToggleText();
    }

    private void updateSoundToggleText() {
        if (soundToggleButton != null) {
            soundToggleButton.setText("Sound: " + (SoundManager.isSoundEnabled() ? "ON" : "OFF"));
        }
    }

    /** Opens the mode selection page.*/
    @FXML
    private void handleStart(){
        viewManager.showHubMenu();
    }

    @FXML
    private void selectEasy(){
        startGame(Difficulty.EASY);
    }

    @FXML
    private void selectNormal(){
        startGame(Difficulty.NORMAL);
    }

    @FXML
    private void selectHard(){
        startGame(Difficulty.HARD);
    }

    @FXML
    private void selectSpeed(){
        startGame(Difficulty.SPEED);
    }

    @FXML
    private void handleDifficulty(){
        viewManager.showDifficultyMenu();
    }

    @FXML
    private void handleHighScores(){
        viewManager.showHighScores();
    }

    @FXML
    private void handleInstructions(){
        viewManager.showInstructions();
    }

    @FXML
    private void handleDailyChallenge(){
        viewManager.showDailyChallenge();
    }

    @FXML
    private void handleSettings() {
        viewManager.showSettings();
    }

    @FXML
    private void handleHome(){
        viewManager.showMainMenu();
    }

    @FXML
    private void handleStartDailyChallenge() {
        LocalDate today = LocalDate.now();
        Random dailyRandom = new Random(today.toEpochDay());
        startGame(Difficulty.NORMAL, dailyRandom, today);
    }

    @FXML
    private void handleHub(){
        viewManager.showHubMenu();
    }

    /**
     * Starts a regular round with the selected rules.
     *
     * @param difficulty mode that determines speed, wall behavior and obstacles
     */
    public void startGame(Difficulty difficulty) {
        startGame(difficulty, new Random(), null);
    }

    /** Creates and displays a regular or seeded daily-challenge round. */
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
