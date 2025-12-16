package Engine;

import model.*;
import policy.*;

import java.util.*;

public class TimetableManager {

    private List<Course> courses;
    private List<Room> rooms;
    private List<ScheduledClass> scheduled;

    private List<ClashPolicy> policies;

    private final int DAYS = 5;            // Monday–Friday
    private final int SLOTS_PER_DAY = 8;   // 8 periods per day


    public TimetableManager(List<Course> courses, List<Room> rooms) {
        this.courses = new ArrayList<>(courses);
        this.rooms = new ArrayList<>(rooms);
        this.scheduled = new ArrayList<>();

        policies = Arrays.asList(
                new FacultyClashPolicy(),
                new RoomClashPolicy(),
                new GroupClashPolicy()
        );
    }


    // ------------------------ GENERATE TIMETABLE ------------------------
    public boolean generateTimetable() {

        // Sort by required capacity + duration
        courses.sort((a, b) -> {
            int cmp = Integer.compare(b.getRequiredCapacity(), a.getRequiredCapacity());
            if (cmp != 0) return cmp;
            return Integer.compare(b.getDurationSlots(), a.getDurationSlots());
        });

        return backtrackPlace(0);
    }


    // ------------------------ BALANCED ROUND-ROBIN DAY DISTRIBUTION ------------------------
    private boolean backtrackPlace(int index) {

        if (index >= courses.size()) return true;

        Course c = courses.get(index);

        // ROUND ROBIN DAY DISTRIBUTION
        int startDay = index % DAYS;

        for (int d = 0; d < DAYS; d++) {

            int day = (startDay + d) % DAYS;

            for (int time = 0; time < SLOTS_PER_DAY; time++) {

                if (!canPlaceCourseAt(c, day, time)) continue;

                for (Room room : rooms) {

                    if (room.getCapacity() < c.getRequiredCapacity())
                        continue;

                    List<ScheduledClass> block = new ArrayList<>();

                    for (int dt = 0; dt < c.getDurationSlots(); dt++) {
                        block.add(new ScheduledClass(
                                c,
                                new Slot(day, time + dt),
                                room
                        ));
                    }

                    if (hasClash(block)) continue;

                    scheduled.addAll(block);

                    if (backtrackPlace(index + 1)) return true;

                    for (int i = 0; i < c.getDurationSlots(); i++)
                        scheduled.remove(scheduled.size() - 1);
                }
            }
        }
        return false;
    }


    private boolean isSlotUsed(int day, int time) {
        for (ScheduledClass sc : scheduled) {
            if (sc.getSlot().getDay() == day && sc.getSlot().getTime() == time) {
                return true;
            }
        }
        return false;
    }


    private boolean canPlaceCourseAt(Course c, int day, int time) {

        if (time + c.getDurationSlots() > SLOTS_PER_DAY) return false;

        for (int dt = 0; dt < c.getDurationSlots(); dt++) {
            if (isSlotUsed(day, time + dt)) return false;
        }

        return true;
    }


    private boolean hasClash(List<ScheduledClass> block) {
        for (ScheduledClass cand : block) {
            for (ScheduledClass ex : scheduled) {
                for (ClashPolicy p : policies) {
                    if (p.hasClash(cand, ex)) return true;
                }
            }
        }
        return false;
    }


    // ---------------------------- VALIDATION ----------------------------
    public List<String> validateSchedule(List<ScheduledClass> list) {
        List<String> clashes = new ArrayList<>();

        for (int i = 0; i < list.size(); i++) {
            for (int j = i + 1; j < list.size(); j++) {

                ScheduledClass a = list.get(i);
                ScheduledClass b = list.get(j);

                for (ClashPolicy p : policies) {
                    if (p.hasClash(a, b)) {
                        clashes.add(
                                "Clash between " + a + " AND " + b +
                                        " (Policy: " + p.getClass().getSimpleName() + ")"
                        );
                    }
                }
            }
        }
        return clashes;
    }


    public List<ScheduledClass> getScheduled() { return scheduled; }


    // ---------------------------- PRINTING ----------------------------
    public void printPrettyTimetable() {

        String[] dayNames = {"Monday", "Tuesday", "Wednesday", "Thursday", "Friday"};
        String[] timeSlots = {
                "9:00 - 10:00",
                "10:00 - 11:00",
                "11:00 - 12:00",
                "12:00 - 1:00",
                "2:00 - 3:00",
                "3:00 - 4:00",
                "4:00 - 5:00",
                "5:00 - 6:00"
        };

        System.out.println("\n=============== DAILY TIMETABLE ===============\n");

        for (int day = 0; day < DAYS; day++) {

            System.out.println("🗓 " + dayNames[day]);
            System.out.println("-----------------------------------------");

            for (int slot = 0; slot < SLOTS_PER_DAY; slot++) {

                boolean found = false;

                for (ScheduledClass sc : scheduled) {

                    if (sc.getSlot().getDay() == day && sc.getSlot().getTime() == slot) {
                        System.out.println(timeSlots[slot] + " → "
                                + sc.getCourse().getId() + " - "
                                + sc.getCourse().getName()
                                + " (Room " + sc.getRoom().getId() + ")");
                        found = true;
                    }
                }

                if (!found) {
                    System.out.println(timeSlots[slot] + " → --");
                }
            }

            System.out.println();
        }
    }



    public void printActualTimetable() {

        String[] dayNames = {"Monday", "Tuesday", "Wednesday", "Thursday", "Friday"};
        String[] timeSlots = {
                "9–10", "10–11", "11–12", "12–1",
                "2–3", "3–4", "4–5", "5–6"
        };

        System.out.println("\n=============== WEEKLY TIMETABLE GRID ===============\n");

        // Header row
        System.out.printf("%-12s", " ");
        for (String slot : timeSlots) {
            System.out.printf("| %-8s", slot);
        }
        System.out.println();
        System.out.println("--------------------------------------------------------------------------------");

        // For each day, print row
        for (int day = 0; day < DAYS; day++) {

            System.out.printf("%-12s", dayNames[day]);

            for (int slot = 0; slot < SLOTS_PER_DAY; slot++) {

                String entry = "--";

                for (ScheduledClass sc : scheduled) {
                    if (sc.getSlot().getDay() == day &&
                        sc.getSlot().getTime() == slot) {
                        entry = sc.getCourse().getId();
                        break;
                    }
                }

                System.out.printf("| %-8s", entry);
            }

            System.out.println();
        }

        System.out.println("--------------------------------------------------------------------------------");
    }

}