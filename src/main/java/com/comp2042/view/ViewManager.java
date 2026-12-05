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

/** Loads FXML pages and manages the menu and gameplay stages. */
public class ViewManager {

    private Stage primaryStage = new Stage();
    private AnchorPane root;

    private Stage gameStage;

    private Image snakeLogo = new Image("resources/views/res/SnakeLogoWhite.png");

    /** Creates a view manager with a primary menu stage. */
    public ViewManager() {
    }

    /** Loads and displays the initial start page. */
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

    /** {@return the stage used to display menu and information pages} */
    public Stage getPrimaryStage() {
        return primaryStage;
    }

    /** Creates and configures the reusable gameplay stage. */
    public void initGameStage() {
        gameStage = new Stage();
        gameStage.setTitle("Snake Game");
        gameStage.getIcons().add(snakeLogo);
        gameStage.setResizable(false);
    }

    /** {@return the gameplay stage, or {@code null} before initialization} */
    public Stage getGameStage() {
        return gameStage;
    }

    /**
     * Creates a configured gameplay stage without showing it.
     *
     * @return a new, initially hidden gameplay stage
     */
    public Stage createGameStage(){
        Stage stage = new Stage();
        stage.setTitle("Snake Game");
        stage.getIcons().add(snakeLogo);
        stage.setResizable(false);
        return stage;
    }

    /**
     * Loads an FXML resource into the primary stage and displays it.
     *
     * @param resourcePath absolute classpath path of the FXML page
     * @throws IllegalStateException if the resource is missing or cannot be loaded
     */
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

    /** Opens the initial start page. */
    public void showMainMenu(){
        showMenu("/resources/views/MainMenu.fxml");
    }

    /** Opens the difficulty selection page. */
    public void showDifficultyMenu(){
        showMenu("/resources/views/DifficultyMenu.fxml");
    }

    /** Opens the page containing the top five saved scores. */
    public void showHighScores(){
        showMenu("/resources/views/HighScores.fxml");
    }

    /** Opens the gameplay instructions page. */
    public void showInstructions(){
        showMenu("/resources/views/Instructions.fxml");
    }

    /** Opens today's challenge information page. */
    public void showDailyChallenge(){
        showMenu("/resources/views/DailyChallenge.fxml");
    }

    /** Opens the sound settings page. */
    public void showSettings() {
        showMenu("/resources/views/Settings.fxml");
    }

    /** Opens the feature hub page. */
    public void showHubMenu(){
        showMenu("/resources/views/HubMenu.fxml");
    }

}
