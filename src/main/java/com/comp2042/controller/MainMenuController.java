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

/** Starts a game from the JavaFX main menu. */
public class MainMenuController {
    private static final int BOARD_WIDTH = 20;
    private static final int BOARD_HEIGHT = 20;
    private static final boolean POWER_UP = true;
    private static final Difficulty DEFAULT_DIFFICULTY = Difficulty.NORMAL;

    private final ViewManager viewManager = Main.getViewManager();

    /** Creates the controller when JavaFX loads the main-menu FXML. */
    public MainMenuController() {
    }

    /** Creates the default game and switches from the main menu to its stage. */
    public void handleStart() {
        viewManager.initGameStage();
        Stage gameStage = viewManager.getGameStage();
        Stage mainMenu = viewManager.getPrimaryStage();

        Board board = new Board(BOARD_WIDTH, BOARD_HEIGHT);
        Game game = new Game(board, POWER_UP, DEFAULT_DIFFICULTY);
        Snake snake = new Snake(board, game.wrapsAtWalls());
        Coin coin = new NormalCoin(board.randomFreeCell(snake));
        GameView gameView = new GameView(board);
        new GameController(snake, coin, game, gameView, gameStage, mainMenu::show);

        gameStage.setScene(gameView.getScene());
        gameStage.show();
        mainMenu.close();
    }
}

