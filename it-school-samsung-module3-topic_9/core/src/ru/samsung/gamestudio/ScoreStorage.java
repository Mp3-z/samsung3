package ru.samsung.gamestudio;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Preferences;

public final class ScoreStorage {

    private static final String PREF_NAME = "space_cleaner_prefs";
    private static final String KEY_HIGH_SCORE = "high_score";

    private ScoreStorage() {
    }

    public static int loadHighScore() {
        return prefs().getInteger(KEY_HIGH_SCORE, 0);
    }

    public static void saveIfHigh(int score) {
        Preferences p = prefs();
        int best = p.getInteger(KEY_HIGH_SCORE, 0);
        if (score > best) {
            p.putInteger(KEY_HIGH_SCORE, score);
            p.flush();
        }
    }

    public static void clearHighScore() {
        Preferences p = prefs();
        p.remove(KEY_HIGH_SCORE);
        p.flush();
    }

    private static Preferences prefs() {
        return Gdx.app.getPreferences(PREF_NAME);
    }
}
