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

public class ViewManager {

    private Stage primaryStage = new Stage();
    private AnchorPane root;

    private Stage gameStage;

    private Image snakeLogo = new Image("resources/views/res/SnakeLogoWhite.png");

    public ViewManager() {
    }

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

    public Stage getPrimaryStage() {
        return primaryStage;
    }

    public void initGameStage() {
        gameStage = new Stage();
        gameStage.setTitle("Snake Game");
        gameStage.getIcons().add(snakeLogo);
        gameStage.setResizable(false);
    }

    public Stage getGameStage() {
        return gameStage;
    }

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

    public void showMainMenu(){
        showMenu("/resources/views/MainMenu.fxml");
    }

    public void showDifficultyMenu(){
        showMenu("/resources/views/DifficultyMenu.fxml");
    }

    public void showHighScores(){
        showMenu("/resources/views/HighScores.fxml");
    }

    public void showInstructions(){
        showMenu("/resources/views/Instructions.fxml");
    }

    public void showDailyChallenge(){
        showMenu("/resources/views/DailyChallenge.fxml");
    }

    public void showSettings() {
        showMenu("/resources/views/Settings.fxml");
    }

    public void showHubMenu(){
        showMenu("/resources/views/HubMenu.fxml");
    }

}
