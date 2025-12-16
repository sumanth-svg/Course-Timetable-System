package model;

public class Slot {

    private int day;   // 0–4
    private int time;  // 0–7 (8 slots/day)

    public Slot(int day, int time) {
        this.day = day;
        this.time = time;
    }

    public int getDay() { return day; }
    public int getTime() { return time; }

    @Override
    public String toString() {
        return "Day " + day + " Slot " + time;
    }
}