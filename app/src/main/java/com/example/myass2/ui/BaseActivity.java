package com.example.myass2.ui;

import android.content.Context;

import androidx.appcompat.app.AppCompatActivity;

import com.example.myass2.data.PreferencesManager;
import com.example.myass2.utils.LocaleHelper;

/**
 * Abstract BaseActivity applying the user's saved language preference to the Base Context.
 */
public abstract class BaseActivity extends AppCompatActivity {

    @Override
    protected void attachBaseContext(Context newBase) {
        PreferencesManager preferencesManager = PreferencesManager.getInstance(newBase);
        String language = preferencesManager.getLanguage();
        Context localizedContext = LocaleHelper.setLocale(newBase, language);
        super.attachBaseContext(localizedContext);
    }
}
