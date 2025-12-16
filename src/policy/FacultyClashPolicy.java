package policy;

import model.ScheduledClass;

public class FacultyClashPolicy implements ClashPolicy {

    @Override
    public boolean hasClash(ScheduledClass a, ScheduledClass b) {
        if (a.getCourse().getFacultyId() == null || b.getCourse().getFacultyId() == null)
            return false;

        if (!a.getCourse().getFacultyId().equals(b.getCourse().getFacultyId()))
            return false;

        // same faculty and same slot -> clash
        return a.getSlot().getDay() == b.getSlot().getDay() &&
               a.getSlot().getTime() == b.getSlot().getTime();
    }
}