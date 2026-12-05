package com.comp2042.service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.prefs.Preferences;

/** Stores the five highest scores on this computer.*/
public class HighScoreStore {
    private static final Preferences PREFS=
            Preferences.userNodeForPackage(HighScoreStore.class);
    private static final String KEY = "topScores";

    /**
     * One saved result, consisting of a score and the mode in which it was earned.
     *
     * @param score points earned in the game
     * @param mode game mode in which the score was earned
     */
    public record ScoreEntry(int score, String mode){}

    /** Prevents instances of this preference-backed utility class. */
    private HighScoreStore(){}

    /**
     * Reads and sorts saved results from highest to lowest.
     *
     * @return an immutable list of saved scores
     */
    public static List<ScoreEntry> getTopScores(){
        String saved = PREFS.get(KEY,"");
        List<ScoreEntry> scores = new ArrayList<>();

        if (!saved.isBlank()){
            for (String item : saved.split(",")){
                String[] parts = item.split("\\|", 2);
                if (parts.length == 2){
                    try{
                        scores.add(new ScoreEntry(
                                Integer.parseInt(parts[0]),
                                parts[1]
                        ));
                    }catch (NumberFormatException ignored){
                        //Skip malformed saved entries.
                    }
                }
            }
        }

        scores.sort(Comparator.comparingInt(ScoreEntry::score).reversed());
        return List.copyOf(scores);
    }

    /**
     * Adds a positive result and keeps only the five highest scores.
     *
     * @param score score achieved by the player
     * @param mode difficulty or challenge mode associated with the score
     */
    public static void addScore(int score, String mode){
        if (score <= 0){
            return;
        }

        List<ScoreEntry> scores = new ArrayList<>(getTopScores());
        scores.add(new ScoreEntry(score, mode));
        scores.sort(Comparator.comparingInt(ScoreEntry::score).reversed());

        if (scores.size() > 5){
            scores = new ArrayList<> (scores.subList(0,5));
        }

        String saved = scores.stream()
                .map(entry -> entry.score() + "|" + entry.mode())
                .reduce((first,second) -> first + "," + second)
                .orElse("");

        PREFS.put(KEY, saved);
    }
}
