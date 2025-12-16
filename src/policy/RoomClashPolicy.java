package policy;

import model.ScheduledClass;

public class RoomClashPolicy implements ClashPolicy {

    @Override
    public boolean hasClash(ScheduledClass a, ScheduledClass b) {
        if (a.getRoom() == null || b.getRoom() == null) return false;

        if (!a.getRoom().getId().equals(b.getRoom().getId())) return false;

        return a.getSlot().getDay() == b.getSlot().getDay() &&
               a.getSlot().getTime() == b.getSlot().getTime();
    }
}