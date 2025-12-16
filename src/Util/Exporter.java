package Util;

import model.ScheduledClass;
import java.util.List;

public interface Exporter {

    void exportTimetable(List<ScheduledClass> schedule, String path);

    void exportClashes(List<String> clashes, String path);
}