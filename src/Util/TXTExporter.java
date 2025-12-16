package Util;

import model.ScheduledClass;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

public class TXTExporter implements Exporter {

    @Override
    public void exportTimetable(List<ScheduledClass> schedule, String path) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(path))) {
            for (ScheduledClass sc : schedule) {
                bw.write(sc.toString());
                bw.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error writing timetable file: " + e.getMessage());
        }
    }

    @Override
    public void exportClashes(List<String> clashes, String path) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(path))) {
            for (String clash : clashes) {
                bw.write(clash);
                bw.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error writing clashes file: " + e.getMessage());
        }
    }
}