package com.example.myass2.data;

import android.content.Context;
import android.content.SharedPreferences;

/**
 * Singleton class managing persistent app configuration via SharedPreferences.
 */
public class PreferencesManager {
    private static final String PREF_NAME = "smart_learn_prefs";
    private static final String KEY_LANGUAGE = "key_language";
    private static final String KEY_TEXT_SIZE = "key_text_size";

    public static final String LANG_ENGLISH = "en";
    public static final String LANG_ARABIC = "ar";

    public enum TextSize {
        SMALL(14f, 18f, 12f),
        MEDIUM(17f, 22f, 14f),
        LARGE(21f, 26f, 17f);

        private final float bodySizeSp;
        private final float titleSizeSp;
        private final float subtitleSizeSp;

        TextSize(float bodySizeSp, float titleSizeSp, float subtitleSizeSp) {
            this.bodySizeSp = bodySizeSp;
            this.titleSizeSp = titleSizeSp;
            this.subtitleSizeSp = subtitleSizeSp;
        }

        public float getBodySizeSp() {
            return bodySizeSp;
        }

        public float getTitleSizeSp() {
            return titleSizeSp;
        }

        public float getSubtitleSizeSp() {
            return subtitleSizeSp;
        }
    }

    private static PreferencesManager instance;
    private final SharedPreferences preferences;

    private PreferencesManager(Context context) {
        preferences = context.getApplicationContext().getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
    }

    public static synchronized PreferencesManager getInstance(Context context) {
        if (instance == null) {
            instance = new PreferencesManager(context);
        }
        return instance;
    }

    public String getLanguage() {
        return preferences.getString(KEY_LANGUAGE, LANG_ENGLISH);
    }

    public void setLanguage(String language) {
        preferences.edit().putString(KEY_LANGUAGE, language).apply();
    }

    public TextSize getTextSize() {
        String sizeName = preferences.getString(KEY_TEXT_SIZE, TextSize.MEDIUM.name());
        try {
            return TextSize.valueOf(sizeName);
        } catch (IllegalArgumentException e) {
            return TextSize.MEDIUM;
        }
    }

    public void setTextSize(TextSize textSize) {
        preferences.edit().putString(KEY_TEXT_SIZE, textSize.name()).apply();
    }
}
