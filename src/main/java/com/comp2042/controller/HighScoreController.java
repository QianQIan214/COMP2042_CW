package com.comp2042.controller;

import com.comp2042.app.Main;
import com.comp2042.service.HighScoreStore;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

/** Builds the high-score list from locally saved score entries. */
public class HighScoreController {
    /** Populates the page with up to five scores when its FXML is loaded. */
    @FXML
    private VBox scoreList;

    /** Returns the player to the feature hub. */
    @FXML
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
    private void handleHome(){
        Main.getViewManager().showHubMenu();
    }
}
