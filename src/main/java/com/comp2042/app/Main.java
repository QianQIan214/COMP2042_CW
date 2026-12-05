package com.comp2042.app;

import com.comp2042.view.ViewManager;
import javafx.application.Application;
import javafx.stage.Stage;

/** Entry point for launching the Snake Game JavaFX application. */
public class Main extends Application {
    private static ViewManager viewManager;

    /** Creates the JavaFX application instance. */
    public Main() {
    }

    /** Creates the shared view manager and opens the start page. */
    @Override
    public void start(Stage primaryStage) {
        viewManager = new ViewManager();
        viewManager.initalizeMainMenu();
    }

    /**
     * Launches the JavaFX application runtime.
     *
     * @param args command-line arguments passed to the JavaFX launcher
     */
    public static void main(String[] args) {
        launch(args);
    }

    /**
     * Returns the view manager created during application startup.
     *
     * @return shared view manager, or {@code null} before startup
     */
    public static ViewManager getViewManager() {
        return viewManager;
    }
}
