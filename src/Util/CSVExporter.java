package Util;

import model.ScheduledClass;
import java.io.*;
import java.nio.charset.Charset;
import java.util.List;

public class CSVExporter implements Exporter {

    private static final Charset EXCEL_CHARSET = Charset.forName("Windows-1252");

    @Override
    public void exportTimetable(List<ScheduledClass> scheduled, String path) {

        // PURE ASCII TIME LABELS
        String[] timeSlots = {"9-10","10-11","11-12","12-1","2-3","3-4","4-5","5-6"};
        String[] dayNames = {"Monday","Tuesday","Wednesday","Thursday","Friday"};

        try (PrintWriter pw = new PrintWriter(
                new OutputStreamWriter(new FileOutputStream(path), EXCEL_CHARSET))) {

            // Header Row
        	pw.print("Day/Time");
        	for (String t : timeSlots) pw.print(",'"+ t + "'");
        	pw.println();


            // For each day
            for (int day = 0; day < 5; day++) {
                pw.print(dayNames[day]);

                for (int slot = 0; slot < 8; slot++) {

                    String entry = "--";

                    for (ScheduledClass sc : scheduled) {
                        if (sc.getSlot().getDay() == day &&
                            sc.getSlot().getTime() == slot) {
                            entry = sc.getCourse().getId();
                            break;
                        }
                    }

                    pw.print("," + entry);
                }

                pw.println();
            }

        } catch (IOException e) {
            System.out.println("CSV Export failed: " + e.getMessage());
        }
    }

    @Override
    public void exportClashes(List<String> clashes, String path) {
        try (PrintWriter pw = new PrintWriter(
                new OutputStreamWriter(new FileOutputStream(path), EXCEL_CHARSET))) {
            if (clashes.isEmpty()) pw.println("No clashes found.");
            else clashes.forEach(pw::println);
        } catch (IOException e) {
            System.out.println("Export failed: " + e.getMessage());
        }
    }
}