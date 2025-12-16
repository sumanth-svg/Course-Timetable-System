package model;

public class ScheduledClass {

    private Course course;
    private Slot slot;
    private Room room;

    public ScheduledClass(Course course, Slot slot, Room room) {
        this.course = course;
        this.slot = slot;
        this.room = room;
    }

    public Course getCourse() { return course; }
    public Slot getSlot() { return slot; }
    public Room getRoom() { return room; }

    @Override
    public String toString() {
        return course.getId() + " (" + course.getName() + ") @ Day " +
                slot.getDay() + " Slot " + slot.getTime() + " in Room " +
                room.getId();
    }
}