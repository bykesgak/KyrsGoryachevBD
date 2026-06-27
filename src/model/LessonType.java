package model;

public class LessonType {

    private int lessonTypeId;
    private String name;

    public LessonType() {
    }

    public LessonType(int lessonTypeId, String name) {
        this.lessonTypeId = lessonTypeId;
        this.name = name;
    }

    public int getLessonTypeId() {
        return lessonTypeId;
    }

    public void setLessonTypeId(int lessonTypeId) {
        this.lessonTypeId = lessonTypeId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
    @Override
    public String toString() {
        return name;
    }
}