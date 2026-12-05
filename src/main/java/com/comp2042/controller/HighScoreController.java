package com.comp2042.controller;

import com.comp2042.app.Main;
import com.comp2042.service.HighScoreStore;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

/** Populates the high-score page and handles navigation back to the game hub. */
public class HighScoreController {
    @FXML
    private VBox scoreList;

    /** Creates the controller used by the high-score FXML page. */
    public HighScoreController() {
    }

    @FXML
    /** Loads the five highest saved scores into the page. */
    private void initialize(){
        var scores = HighScoreStore.getTopScores();

        if (scores.isEmpty()){
            Label emptyMessage = new Label("No records yet - start a game to set a score!");
            emptyMessage.getStyleClass().add("score-entry");
            scoreList.getChildren().add(emptyMessage);
            return;
        }

        for (int i = 0; i < scores.size(); i++){
            var entry = scores.get(i);
            Label scoreLabel = new Label((i + 1) + ". " + entry.score() + " points - " + entry.mode());
            scoreLabel.getStyleClass().add("score-entry");
            scoreList.getChildren().add(scoreLabel);
        }
    }

    @FXML
    /** Returns the player to the game hub. */
    private void handleHome(){
        Main.getViewManager().showHubMenu();
    }
}
