package com.comp2042.service;

import java.time.LocalDate;
import java.util.prefs.Preferences;

/** Stores the best score for each local-calendar-day challenge. */
public final class DailyChallengeStore {
    public static final int TARGET_SCORE = 50;

    private static final Preferences PREFERENCES =
            Preferences.userNodeForPackage(DailyChallengeStore.class);
    private static final String KEY_PREFIX = "dailyBest.";

    private DailyChallengeStore() {
    }

    /**
     * Returns the best score saved for a local calendar date.
     *
     * @param date challenge date whose score should be read
     * @return the saved score, or zero if no score has been recorded
     */
    public static int getBestScore(LocalDate date) {
        return PREFERENCES.getInt(keyFor(date), 0);
    }

    /**
     * Saves a score when it beats the existing best for that date.
     *
     * @param date date of the challenge round
     * @param score score earned in that round
     */
    public static void recordScore(LocalDate date, int score) {
        if (score > getBestScore(date)) {
            PREFERENCES.putInt(keyFor(date), score);
        }
    }

    private static String keyFor(LocalDate date) {
        return KEY_PREFIX + date;
    }
}
