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

    public static int getBestScore(LocalDate date) {
        return PREFERENCES.getInt(keyFor(date), 0);
    }

    public static void recordScore(LocalDate date, int score) {
        if (score > getBestScore(date)) {
            PREFERENCES.putInt(keyFor(date), score);
        }
    }

    private static String keyFor(LocalDate date) {
        return KEY_PREFIX + date;
    }
}
