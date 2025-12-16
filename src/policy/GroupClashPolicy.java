package policy;

import model.ScheduledClass;

public class GroupClashPolicy implements ClashPolicy {

    @Override
    public boolean hasClash(ScheduledClass a, ScheduledClass b) {
        if (a.getCourse().getGroupId() == null || b.getCourse().getGroupId() == null)
            return false;

        if (!a.getCourse().getGroupId().equals(b.getCourse().getGroupId()))
            return false;

        return a.getSlot().getDay() == b.getSlot().getDay() &&
               a.getSlot().getTime() == b.getSlot().getTime();
    }
}