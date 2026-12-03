package com.comp2042.view;

import com.comp2042.app.Main;
import com.comp2042.controller.MainMenuController;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.layout.AnchorPane;
import javafx.fxml.FXMLLoader;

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

    public void showDifficultyMenu(){
        try{
            FXMLLoader loader = new FXMLLoader(
                    Main.class.getResource("/resources/views/DifficultyMenu.fxml")
            );
            AnchorPane root = loader.load();
            primaryStage.setScene(new Scene (root));
            primaryStage.show();
        }catch (IOException exception){
            throw new IllegalStateException("Could not load the difficulty menu.",exception);
        }
    }

    public Stage createGameStage(){
        Stage stage = new Stage();
        stage.setTitle("Snake Game");
        stage.getIcons().add(snakeLogo);
        stage.setResizable(false);
        return stage;
    }

}
