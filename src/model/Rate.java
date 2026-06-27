package model;

public class Rate {

    private int rateId;
    private Subject subject;
    private LessonType lessonType;
    private double hourCost;

    public Rate() {
    }

    public Rate(int rateId, Subject subject,
                LessonType lessonType, double hourCost) {
        this.rateId = rateId;
        this.subject = subject;
        this.lessonType = lessonType;
        this.hourCost = hourCost;
    }

    public int getRateId() {
        return rateId;
    }

    public void setRateId(int rateId) {
        this.rateId = rateId;
    }

    public Subject getSubject() {
        return subject;
    }

    public void setSubject(Subject subject) {
        this.subject = subject;
    }

    public LessonType getLessonType() {
        return lessonType;
    }

    public void setLessonType(LessonType lessonType) {
        this.lessonType = lessonType;
    }

    public double getHourCost() {
        return hourCost;
    }

    public void setHourCost(double hourCost) {
        this.hourCost = hourCost;
    }
}
