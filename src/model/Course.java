package model;

public class Course {

    private String id;
    private String name;
    private String facultyId;
    private String groupId;
    private int requiredCapacity;
    private int durationSlots;

    public Course(String id, String name, String facultyId, String groupId,
                  int requiredCapacity, int durationSlots) {
        this.id = id;
        this.name = name;
        this.facultyId = facultyId;
        this.groupId = groupId;
        this.requiredCapacity = requiredCapacity;
        this.durationSlots = durationSlots;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getFacultyId() { return facultyId; }
    public String getGroupId() { return groupId; }
    public int getRequiredCapacity() { return requiredCapacity; }
    public int getDurationSlots() { return durationSlots; }

    @Override
    public String toString() {
        return id + " (" + name + ", faculty=" + facultyId + ", group=" + groupId + ", dur=" + durationSlots + ")";
    }
}