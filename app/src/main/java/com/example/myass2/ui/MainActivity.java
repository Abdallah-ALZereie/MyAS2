package com.example.myass2.ui;

import android.content.Intent;
import android.os.Bundle;
import android.util.TypedValue;

import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.myass2.R;
import com.example.myass2.data.LessonRepository;
import com.example.myass2.data.PreferencesManager;
import com.example.myass2.databinding.ActivityMainBinding;
import com.example.myass2.model.Lesson;

import java.util.List;

/**
 * Main dashboard displaying course overview and lesson list.
 */
public class MainActivity extends BaseActivity {

    private ActivityMainBinding binding;
    private LessonAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        setSupportActionBar(binding.toolbar);

        binding.toolbar.setOnMenuItemClickListener(item -> {
            if (item.getItemId() == R.id.action_settings) {
                Intent intent = new Intent(MainActivity.this, SettingsActivity.class);
                startActivity(intent);
                return true;
            }
            return false;
        });

        setupRecyclerView();
    }

    @Override
    public boolean onCreateOptionsMenu(android.view.Menu menu) {
        getMenuInflater().inflate(R.menu.main_menu, menu);
        return true;
    }

    private void setupRecyclerView() {
        binding.recyclerViewLessons.setLayoutManager(new LinearLayoutManager(this));
        List<Lesson> lessons = LessonRepository.getInstance().getAllLessons();
        PreferencesManager.TextSize textSize = PreferencesManager.getInstance(this).getTextSize();

        adapter = new LessonAdapter(lessons, textSize, lesson -> {
            Intent intent = new Intent(MainActivity.this, LessonDetailActivity.class);
            intent.putExtra(LessonDetailActivity.EXTRA_LESSON_ID, lesson.getId());
            startActivity(intent);
        });

        binding.recyclerViewLessons.setAdapter(adapter);
    }

    @Override
    protected void onResume() {
        super.onResume();
        applyDynamicTextSize();
    }

    private void applyDynamicTextSize() {
        PreferencesManager.TextSize textSize = PreferencesManager.getInstance(this).getTextSize();
        binding.tvHeaderTitle.setTextSize(TypedValue.COMPLEX_UNIT_SP, textSize.getTitleSizeSp());
        binding.tvHeaderSubtitle.setTextSize(TypedValue.COMPLEX_UNIT_SP, textSize.getBodySizeSp());

        if (adapter != null) {
            adapter.updateTextSize(textSize);
        }
    }
}
