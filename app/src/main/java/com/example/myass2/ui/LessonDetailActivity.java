package com.example.myass2.ui;

import android.os.Bundle;
import android.util.TypedValue;

import com.example.myass2.R;
import com.example.myass2.data.LessonRepository;
import com.example.myass2.data.PreferencesManager;
import com.example.myass2.databinding.ActivityLessonDetailBinding;
import com.example.myass2.model.Lesson;

/**
 * Reading activity displaying comprehensive educational content with dynamic typography.
 */
public class LessonDetailActivity extends BaseActivity {

    public static final String EXTRA_LESSON_ID = "extra_lesson_id";

    private ActivityLessonDetailBinding binding;
    private Lesson lesson;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityLessonDetailBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        int lessonId = getIntent().getIntExtra(EXTRA_LESSON_ID, 1);
        lesson = LessonRepository.getInstance().getLessonById(lessonId);

        if (lesson == null) {
            lesson = LessonRepository.getInstance().getLessonById(1);
        }

        binding.toolbar.setNavigationOnClickListener(v -> finish());

        bindLessonData();
    }

    private void bindLessonData() {
        if (lesson == null) return;

        binding.tvDetailCategory.setText(lesson.getCategoryResId());
        binding.tvDetailReadTime.setText(lesson.getReadTimeResId());
        binding.tvDetailTitle.setText(lesson.getTitleResId());
        binding.tvDetailTakeaways.setText(lesson.getTakeawaysResId());
        binding.tvDetailContent.setText(lesson.getContentResId());
    }

    @Override
    protected void onResume() {
        super.onResume();
        updateActiveConfigBadge();
        applyDynamicTextSize();
    }

    private void updateActiveConfigBadge() {
        PreferencesManager prefs = PreferencesManager.getInstance(this);
        String lang = prefs.getLanguage();
        PreferencesManager.TextSize textSize = prefs.getTextSize();

        String langStr = PreferencesManager.LANG_ARABIC.equals(lang)
                ? getString(R.string.badge_lang_ar)
                : getString(R.string.badge_lang_en);

        String sizeStr;
        switch (textSize) {
            case SMALL:
                sizeStr = getString(R.string.badge_size_small);
                break;
            case LARGE:
                sizeStr = getString(R.string.badge_size_large);
                break;
            case MEDIUM:
            default:
                sizeStr = getString(R.string.badge_size_medium);
                break;
        }

        String activeConfigText = getString(R.string.active_config_format, langStr, sizeStr);
        binding.tvActivePrefChip.setText(getString(R.string.active_preferences) + ": " + activeConfigText);
    }

    private void applyDynamicTextSize() {
        PreferencesManager.TextSize textSize = PreferencesManager.getInstance(this).getTextSize();

        binding.tvDetailTitle.setTextSize(TypedValue.COMPLEX_UNIT_SP, textSize.getTitleSizeSp());
        binding.tvContentHeader.setTextSize(TypedValue.COMPLEX_UNIT_SP, textSize.getTitleSizeSp());
        binding.tvTakeawaysHeader.setTextSize(TypedValue.COMPLEX_UNIT_SP, textSize.getTitleSizeSp());

        binding.tvDetailContent.setTextSize(TypedValue.COMPLEX_UNIT_SP, textSize.getBodySizeSp());
        binding.tvDetailTakeaways.setTextSize(TypedValue.COMPLEX_UNIT_SP, textSize.getBodySizeSp());

        binding.tvDetailCategory.setTextSize(TypedValue.COMPLEX_UNIT_SP, textSize.getSubtitleSizeSp());
        binding.tvDetailReadTime.setTextSize(TypedValue.COMPLEX_UNIT_SP, textSize.getSubtitleSizeSp());
        binding.tvActivePrefChip.setTextSize(TypedValue.COMPLEX_UNIT_SP, textSize.getSubtitleSizeSp());
    }
}
