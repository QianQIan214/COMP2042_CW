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

    /** Prevents instances of this static sound utility. */
    private SoundManager() {
    }

    /** Loads a sound resource and sets its playback volume. */
    private static AudioClip loadSound(String resourcePath) {
        URL soundUrl = Main.class.getResource(resourcePath);
        if (soundUrl == null) {
            throw new IllegalStateException("Sound effect file not found: " + resourcePath);
        }

        AudioClip clip = new AudioClip(soundUrl.toExternalForm());
        clip.setVolume(0.7);
        return clip;
    }

    /** {@return whether sound effects are currently enabled} */
    public static boolean isSoundEnabled() {
        return soundEnabled;
    }

    /**
     * Toggles sound effects and persists the new preference.
     *
     * @return {@code true} when sound is enabled after the toggle
     */
    public static boolean toggleSound() {
        soundEnabled = !soundEnabled;
        PREFERENCES.putBoolean("soundEnabled", soundEnabled);
        if (!soundEnabled) {
            COIN_SOUND.stop();
        }
        return soundEnabled;
    }

    /** Plays the coin collection effect when sound is enabled. */
    public static void playCoinSound() {
        if (soundEnabled) {
            COIN_SOUND.stop();
            COIN_SOUND.play();
        }
    }
}
