package com.comp2042.service;

import java.time.LocalDate;
import java.util.prefs.Preferences;

/** Stores the best score for each local-calendar-day challenge. */
public final class DailyChallengeStore {
    /** Score required to complete the daily challenge. */
    public static final int TARGET_SCORE = 50;

    private static final Preferences PREFERENCES =
            Preferences.userNodeForPackage(DailyChallengeStore.class);
    private static final String KEY_PREFIX = "dailyBest.";

    /** Prevents instances of this preference-backed utility class. */
    private DailyChallengeStore() {
    }

    /**
     * Reads the saved best score for a calendar date.
     *
     * @param date challenge date whose result is requested
     * @return best score saved for that date, or zero if there is none
     */
    public static int getBestScore(LocalDate date) {
        return PREFERENCES.getInt(keyFor(date), 0);
    }

    /**
     * Saves a score only when it improves that date's existing best.
     *
     * @param date date associated with the challenge
     * @param score score achieved in the challenge
     */
    public static void recordScore(LocalDate date, int score) {
        if (score > getBestScore(date)) {
            PREFERENCES.putInt(keyFor(date), score);
        }
    }

    /** Builds the preference key for one date. */
    private static String keyFor(LocalDate date) {
        return KEY_PREFIX + date;
    }
}
