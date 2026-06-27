package model;

public class Group {

    private int groupId;
    private String name;
    private int studentsCount;

    private Direction direction;
    private Specialty specialty;

    public Group() {}

    public Group(int groupId, String name, int studentsCount,
                 Direction direction, Specialty specialty) {
        this.groupId = groupId;
        this.name = name;
        this.studentsCount = studentsCount;
        this.direction = direction;
        this.specialty = specialty;
    }

    public int getGroupId() {
        return groupId;
    }

    public void setGroupId(int groupId) {
        this.groupId = groupId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getStudentsCount() {
        return studentsCount;
    }

    public void setStudentsCount(int studentsCount) {
        this.studentsCount = studentsCount;
    }

    public Direction getDirection() {
        return direction;
    }

    public void setDirection(Direction direction) {
        this.direction = direction;
    }

    public Specialty getSpecialty() {
        return specialty;
    }

    public void setSpecialty(Specialty specialty) {
        this.specialty = specialty;
    }
    @Override
    public String toString() {
        return name;
    }
}