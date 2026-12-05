package com.comp2042.app;

import com.comp2042.view.ViewManager;
import javafx.application.Application;
import javafx.stage.Stage;

/** Starts the JavaFX application and exposes its shared view manager. */
public class Main extends Application {
    private static ViewManager viewManager;

    /** Creates the view manager and opens the first page. */
    @Override
    public void start(Stage primaryStage) {
        viewManager = new ViewManager();
        viewManager.initalizeMainMenu();
    }

    /** Launches the JavaFX runtime. */
    public static void main(String[] args) {
        launch(args);
    }

    /**
     * Returns the manager created during application startup.
     *
     * @return the shared page and stage manager, or {@code null} before startup
     */
    public static ViewManager getViewManager() {
        return viewManager;
    }
}
