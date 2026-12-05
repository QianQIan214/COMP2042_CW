package com.comp2042.view;

import com.comp2042.app.Main;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import java.net.URL;
import javafx.scene.Parent;

import java.io.IOException;

/** Loads menu pages and manages the menu and game windows. */
public class ViewManager {

    private Stage primaryStage = new Stage();
    private AnchorPane root;

    private Stage gameStage;

    private Image snakeLogo = new Image("resources/views/res/SnakeLogoWhite.png");

    /** Creates a manager with a menu stage and the game's window icon. */
    public ViewManager() {
    }

    /** Loads and displays the initial main menu. */
    public void initalizeMainMenu() {
        try {
            FXMLLoader loader = new FXMLLoader();
            loader.setLocation(Main.class.getResource("/resources/views/MainMenu.fxml"));
            root = loader.load();
        } catch (IOException exception) {
            exception.printStackTrace();
        }

        Scene mainScene = new Scene(root);

        primaryStage.setScene(mainScene);
        primaryStage.setResizable(false);
        primaryStage.getIcons().add(snakeLogo);
        primaryStage.setTitle("Snake Game");
        primaryStage.show();
    }

    /** @return the stage used for menu and information pages */
    public Stage getPrimaryStage() {
        return primaryStage;
    }

    /** Creates and stores a reusable game stage. */
    public void initGameStage() {
        gameStage = new Stage();
        gameStage.setTitle("Snake Game");
        gameStage.getIcons().add(snakeLogo);
        gameStage.setResizable(false);
    }

    /** @return the game stage, or {@code null} if it has not been initialized */
    public Stage getGameStage() {
        return gameStage;
    }

    /** @return a configured, initially hidden stage for a game round */
    public Stage createGameStage(){
        Stage stage = new Stage();
        stage.setTitle("Snake Game");
        stage.getIcons().add(snakeLogo);
        stage.setResizable(false);
        return stage;
    }

    private void showMenu(String resourcePath){
        URL location = Main.class.getResource(resourcePath);
        if (location ==null){
            throw new IllegalStateException("Page resource not found:" + resourcePath);
        }
        try{
            Parent root = new FXMLLoader(location).load();
            primaryStage.setScene(new Scene(root));
            primaryStage.sizeToScene();
            primaryStage.show();
        }catch (IOException exception){
            throw new IllegalStateException("Page failed to load:" + resourcePath,exception);
        }
    }

    /** Opens the start page. */
    public void showMainMenu(){
        showMenu("/resources/views/MainMenu.fxml");
    }

    /** Opens the difficulty selection page. */
    public void showDifficultyMenu(){
        showMenu("/resources/views/DifficultyMenu.fxml");
    }

    /** Opens the five-entry high-score page. */
    public void showHighScores(){
        showMenu("/resources/views/HighScores.fxml");
    }

    /** Opens the gameplay instructions page. */
    public void showInstructions(){
        showMenu("/resources/views/Instructions.fxml");
    }

    /** Opens the daily challenge information page. */
    public void showDailyChallenge(){
        showMenu("/resources/views/DailyChallenge.fxml");
    }

    /** Opens the sound settings page. */
    public void showSettings() {
        showMenu("/resources/views/Settings.fxml");
    }

    /** Opens the in-game feature hub. */
    public void showHubMenu(){
        showMenu("/resources/views/HubMenu.fxml");
    }

}
