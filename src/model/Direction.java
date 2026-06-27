package model;

public class Direction {

    private int directionId;
    private String name;

    public Direction() {
    }

    public Direction(int directionId, String name) {
        this.directionId = directionId;
        this.name = name;
    }

    public int getDirectionId() {
        return directionId;
    }

    public void setDirectionId(int directionId) {
        this.directionId = directionId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}