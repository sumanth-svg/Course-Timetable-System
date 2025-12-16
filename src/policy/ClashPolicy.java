package policy;

import model.ScheduledClass;

public interface ClashPolicy {
    /**
     * Return true if the two scheduled classes conflict according to this policy.
     */
    boolean hasClash(ScheduledClass a, ScheduledClass b);
}