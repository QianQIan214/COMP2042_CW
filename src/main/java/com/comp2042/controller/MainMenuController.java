package com.comp2042.controller;

import com.comp2042.app.Main;
import com.comp2042.entity.Board;
import com.comp2042.entity.Difficulty;
import com.comp2042.entity.Game;
import com.comp2042.entity.Snake;
import com.comp2042.entity.coins.Coin;
import com.comp2042.entity.coins.NormalCoin;
import com.comp2042.view.GameView;
import com.comp2042.view.ViewManager;
import javafx.stage.Stage;
import javafx.fxml.FXML;

/** Starts a game from the JavaFX main menu. */
public class MainMenuController {
    private static final int BOARD_WIDTH = 20;
    private static final int BOARD_HEIGHT = 20;
    private static final boolean POWER_UP = true;

    private final ViewManager viewManager = Main.getViewManager();

    /** Opens the mode selection page.*/
    @FXML
    private void handleStart(){
        viewManager.showDifficultyMenu();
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

    public void startGame(Difficulty difficulty) {
        Stage gameStage = viewManager.createGameStage();
        Stage menuStage = viewManager.getPrimaryStage();

        Board board = new Board(BOARD_WIDTH, BOARD_HEIGHT);
        Game game = new Game(board, POWER_UP, difficulty);
        Snake snake = new Snake(board, game.wrapsAtWalls());
        Coin coin = new NormalCoin(board.randomFreeCell(snake));
        GameView gameView = new GameView(board);

        new GameController(snake, coin, game, gameView, gameStage, menuStage::show);

        gameStage.setScene(gameView.getScene());
        gameStage.show();
        menuStage.close();
    }
}

