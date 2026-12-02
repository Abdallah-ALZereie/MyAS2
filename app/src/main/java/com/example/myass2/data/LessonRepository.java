package com.example.myass2.data;

import com.example.myass2.R;
import com.example.myass2.model.Lesson;

import java.util.ArrayList;
import java.util.List;

/**
 * Repository providing localized educational content for SmartLearn.
 */
public class LessonRepository {

    private static LessonRepository instance;
    private final List<Lesson> lessons;

    private LessonRepository() {
        lessons = new ArrayList<>();
        lessons.add(new Lesson(
                1,
                R.string.lesson_1_title,
                R.string.lesson_1_category,
                R.string.lesson_1_read_time,
                R.string.lesson_1_takeaways,
                R.string.lesson_1_content
        ));
        lessons.add(new Lesson(
                2,
                R.string.lesson_2_title,
                R.string.lesson_2_category,
                R.string.lesson_2_read_time,
                R.string.lesson_2_takeaways,
                R.string.lesson_2_content
        ));
        lessons.add(new Lesson(
                3,
                R.string.lesson_3_title,
                R.string.lesson_3_category,
                R.string.lesson_3_read_time,
                R.string.lesson_3_takeaways,
                R.string.lesson_3_content
        ));
        lessons.add(new Lesson(
                4,
                R.string.lesson_4_title,
                R.string.lesson_4_category,
                R.string.lesson_4_read_time,
                R.string.lesson_4_takeaways,
                R.string.lesson_4_content
        ));
        lessons.add(new Lesson(
                5,
                R.string.lesson_5_title,
                R.string.lesson_5_category,
                R.string.lesson_5_read_time,
                R.string.lesson_5_takeaways,
                R.string.lesson_5_content
        ));
    }

    public static synchronized LessonRepository getInstance() {
        if (instance == null) {
            instance = new LessonRepository();
        }
        return instance;
    }

    public List<Lesson> getAllLessons() {
        return new ArrayList<>(lessons);
    }

    public Lesson getLessonById(int id) {
        for (Lesson lesson : lessons) {
            if (lesson.getId() == id) {
                return lesson;
            }
        }
        return null;
    }
}
