package com.example.myass2.model;

/**
 * Model class representing an educational lesson in SmartLearn.
 */
public class Lesson {
    private final int id;
    private final int titleResId;
    private final int categoryResId;
    private final int readTimeResId;
    private final int takeawaysResId;
    private final int contentResId;

    public Lesson(int id, int titleResId, int categoryResId, int readTimeResId, int takeawaysResId, int contentResId) {
        this.id = id;
        this.titleResId = titleResId;
        this.categoryResId = categoryResId;
        this.readTimeResId = readTimeResId;
        this.takeawaysResId = takeawaysResId;
        this.contentResId = contentResId;
    }

    public int getId() {
        return id;
    }

    public int getTitleResId() {
        return titleResId;
    }

    public int getCategoryResId() {
        return categoryResId;
    }

    public int getReadTimeResId() {
        return readTimeResId;
    }

    public int getTakeawaysResId() {
        return takeawaysResId;
    }

    public int getContentResId() {
        return contentResId;
    }
}
