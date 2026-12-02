package com.example.myass2.ui;

import android.os.Bundle;
import android.util.TypedValue;

import com.example.myass2.R;
import com.example.myass2.data.PreferencesManager;
import com.example.myass2.databinding.ActivitySettingsBinding;
import com.example.myass2.utils.LocaleHelper;

/**
 * Settings Activity managing app language selection, dynamic typography scaling, and live text preview.
 */
public class SettingsActivity extends BaseActivity {

    private ActivitySettingsBinding binding;
    private PreferencesManager preferencesManager;
    private boolean isInitializing = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivitySettingsBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        preferencesManager = PreferencesManager.getInstance(this);

        binding.toolbar.setNavigationOnClickListener(v -> finish());

        setupInitialState();
        setupListeners();
        isInitializing = false;
    }

    private void setupInitialState() {
        String currentLang = preferencesManager.getLanguage();
        if (PreferencesManager.LANG_ARABIC.equals(currentLang)) {
            binding.rbArabic.setChecked(true);
        } else {
            binding.rbEnglish.setChecked(true);
        }

        PreferencesManager.TextSize currentSize = preferencesManager.getTextSize();
        switch (currentSize) {
            case SMALL:
                binding.rbSizeSmall.setChecked(true);
                break;
            case LARGE:
                binding.rbSizeLarge.setChecked(true);
                break;
            case MEDIUM:
            default:
                binding.rbSizeMedium.setChecked(true);
                break;
        }

        applyTextSizesToSettingsUI(currentSize);
    }

    private void setupListeners() {
        binding.rgLanguage.setOnCheckedChangeListener((group, checkedId) -> {
            if (isInitializing) return;

            String newLang = (checkedId == R.id.rbArabic)
                    ? PreferencesManager.LANG_ARABIC
                    : PreferencesManager.LANG_ENGLISH;

            if (!newLang.equals(preferencesManager.getLanguage())) {
                preferencesManager.setLanguage(newLang);
                LocaleHelper.setLocale(SettingsActivity.this, newLang);
                recreate();
            }
        });

        binding.rgTextSize.setOnCheckedChangeListener((group, checkedId) -> {
            if (isInitializing) return;

            PreferencesManager.TextSize selectedSize;
            if (checkedId == R.id.rbSizeSmall) {
                selectedSize = PreferencesManager.TextSize.SMALL;
            } else if (checkedId == R.id.rbSizeLarge) {
                selectedSize = PreferencesManager.TextSize.LARGE;
            } else {
                selectedSize = PreferencesManager.TextSize.MEDIUM;
            }

            preferencesManager.setTextSize(selectedSize);
            applyTextSizesToSettingsUI(selectedSize);
        });
    }

    private void applyTextSizesToSettingsUI(PreferencesManager.TextSize textSize) {
        // Apply text sizes to Settings headers, labels, and radio options
        binding.tvLangTitle.setTextSize(TypedValue.COMPLEX_UNIT_SP, textSize.getTitleSizeSp());
        binding.tvTextSizeTitle.setTextSize(TypedValue.COMPLEX_UNIT_SP, textSize.getTitleSizeSp());

        binding.tvLangDesc.setTextSize(TypedValue.COMPLEX_UNIT_SP, textSize.getBodySizeSp());
        binding.tvTextSizeDesc.setTextSize(TypedValue.COMPLEX_UNIT_SP, textSize.getBodySizeSp());

        binding.rbEnglish.setTextSize(TypedValue.COMPLEX_UNIT_SP, textSize.getBodySizeSp());
        binding.rbArabic.setTextSize(TypedValue.COMPLEX_UNIT_SP, textSize.getBodySizeSp());
        binding.rbSizeSmall.setTextSize(TypedValue.COMPLEX_UNIT_SP, textSize.getBodySizeSp());
        binding.rbSizeMedium.setTextSize(TypedValue.COMPLEX_UNIT_SP, textSize.getBodySizeSp());
        binding.rbSizeLarge.setTextSize(TypedValue.COMPLEX_UNIT_SP, textSize.getBodySizeSp());

        // Update Live Preview Card in real time
        binding.tvPreviewHeader.setTextSize(TypedValue.COMPLEX_UNIT_SP, textSize.getSubtitleSizeSp());
        binding.tvPreviewCategory.setTextSize(TypedValue.COMPLEX_UNIT_SP, textSize.getSubtitleSizeSp());
        binding.tvPreviewTitle.setTextSize(TypedValue.COMPLEX_UNIT_SP, textSize.getTitleSizeSp());
        binding.tvPreviewBody.setTextSize(TypedValue.COMPLEX_UNIT_SP, textSize.getBodySizeSp());
    }
}
