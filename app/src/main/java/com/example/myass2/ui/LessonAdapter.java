package com.example.myass2.ui;

import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myass2.data.PreferencesManager;
import com.example.myass2.databinding.ItemLessonBinding;
import com.example.myass2.model.Lesson;

import java.util.List;

/**
 * RecyclerView Adapter displaying lesson cards with dynamic typography scaling.
 */
public class LessonAdapter extends RecyclerView.Adapter<LessonAdapter.LessonViewHolder> {

    public interface OnLessonClickListener {
        void onLessonClick(Lesson lesson);
    }

    private final List<Lesson> lessons;
    private PreferencesManager.TextSize textSize;
    private final OnLessonClickListener listener;

    public LessonAdapter(List<Lesson> lessons, PreferencesManager.TextSize textSize, OnLessonClickListener listener) {
        this.lessons = lessons;
        this.textSize = textSize;
        this.listener = listener;
    }

    public void updateTextSize(PreferencesManager.TextSize newTextSize) {
        this.textSize = newTextSize;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public LessonViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemLessonBinding binding = ItemLessonBinding.inflate(
                LayoutInflater.from(parent.getContext()),
                parent,
                false
        );
        return new LessonViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull LessonViewHolder holder, int position) {
        Lesson lesson = lessons.get(position);
        holder.bind(lesson, textSize, listener);
    }

    @Override
    public int getItemCount() {
        return lessons.size();
    }

    public static class LessonViewHolder extends RecyclerView.ViewHolder {
        private final ItemLessonBinding binding;

        LessonViewHolder(ItemLessonBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }

        void bind(Lesson lesson, PreferencesManager.TextSize textSize, OnLessonClickListener listener) {
            binding.tvCategory.setText(lesson.getCategoryResId());
            binding.tvReadTime.setText(lesson.getReadTimeResId());
            binding.tvLessonTitle.setText(lesson.getTitleResId());
            binding.tvLessonSnippet.setText(lesson.getTakeawaysResId());

            // Dynamic text scaling across views
            binding.tvLessonTitle.setTextSize(TypedValue.COMPLEX_UNIT_SP, textSize.getTitleSizeSp());
            binding.tvLessonSnippet.setTextSize(TypedValue.COMPLEX_UNIT_SP, textSize.getBodySizeSp());
            binding.tvCategory.setTextSize(TypedValue.COMPLEX_UNIT_SP, textSize.getSubtitleSizeSp());
            binding.tvReadTime.setTextSize(TypedValue.COMPLEX_UNIT_SP, textSize.getSubtitleSizeSp());

            itemView.setOnClickListener(v -> {
                if (listener != null) {
                    listener.onLessonClick(lesson);
                }
            });
        }
    }
}
