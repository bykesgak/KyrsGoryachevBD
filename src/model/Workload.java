package model;

public class Workload {

    private int workloadId;
    private Teacher teacher;
    private Group group;
    private Subject subject;
    private LessonType lessonType;
    private int hoursCount;

    public Workload() {
    }

    public Workload(int workloadId,
                    Teacher teacher,
                    Group group,
                    Subject subject,
                    LessonType lessonType,
                    int hoursCount) {

        this.workloadId = workloadId;
        this.teacher = teacher;
        this.group = group;
        this.subject = subject;
        this.lessonType = lessonType;
        this.hoursCount = hoursCount;
    }

    public int getWorkloadId() {
        return workloadId;
    }

    public void setWorkloadId(int workloadId) {
        this.workloadId = workloadId;
    }

    public Teacher getTeacher() {
        return teacher;
    }

    public void setTeacher(Teacher teacher) {
        this.teacher = teacher;
    }

    public Group getGroup() {
        return group;
    }

    public void setGroup(Group group) {
        this.group = group;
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

    public int getHoursCount() {
        return hoursCount;
    }

    public void setHoursCount(int hoursCount) {
        this.hoursCount = hoursCount;
    }
}