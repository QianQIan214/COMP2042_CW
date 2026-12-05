package com.comp2042.service;

import com.comp2042.app.Main;
import javafx.scene.media.AudioClip;

import java.net.URL;
import java.util.prefs.Preferences;

/** Controls the game's coin sound effect and its on/off setting. */
public final class SoundManager {
    private static final AudioClip COIN_SOUND =
            loadSound("/resources/views/res/coinSound.wav");
    private static final Preferences PREFERENCES =
            Preferences.userNodeForPackage(SoundManager.class);
    private static boolean soundEnabled = PREFERENCES.getBoolean("soundEnabled", true);

    private SoundManager() {
    }

    private static AudioClip loadSound(String resourcePath) {
        URL soundUrl = Main.class.getResource(resourcePath);
        if (soundUrl == null) {
            throw new IllegalStateException("Sound effect file not found: " + resourcePath);
        }

        AudioClip clip = new AudioClip(soundUrl.toExternalForm());
        clip.setVolume(0.7);
        return clip;
    }

    /**
     * Returns whether coin sound effects are enabled.
     *
     * @return {@code true} when sound effects are enabled
     */
    public static boolean isSoundEnabled() {
        return soundEnabled;
    }

    /**
     * Flips and persists the sound-effect setting.
     *
     * @return the new enabled state
     */
    public static boolean toggleSound() {
        soundEnabled = !soundEnabled;
        PREFERENCES.putBoolean("soundEnabled", soundEnabled);
        if (!soundEnabled) {
            COIN_SOUND.stop();
        }
        return soundEnabled;
    }

    /** Plays the coin sound when sound effects are enabled. */
    public static void playCoinSound() {
        if (soundEnabled) {
            COIN_SOUND.stop();
            COIN_SOUND.play();
        }
    }
}
