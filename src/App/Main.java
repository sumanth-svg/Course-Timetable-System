package App;

import Engine.TimetableManager;
import Util.CSVLoader;
import Util.ExporterFactory;
import Util.Exporter;
import model.*;

import java.io.File;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);

        String base = "src/resources/";

        // Load CSV files
        List<Course> courses = CSVLoader.loadCourses(base + "courses.csv");
        List<Room> rooms = CSVLoader.loadRooms(base + "rooms.csv");
        List<Faculty> faculty = CSVLoader.loadFaculty(base + "faculty.csv");
        // enrollments.csv currently optional since group id is in Course

        TimetableManager manager = new TimetableManager(courses, rooms);

        while (true) {

            System.out.println("\n==============================");
            System.out.println(" COURSE TIMETABLING SYSTEM ");
            System.out.println("==============================");
            System.out.println("1. Generate Timetable");
            System.out.println("2. Validate Timetable");
            System.out.println("3. List Clashes");
            System.out.println("4. Export Timetable");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            int choice;
            try {
                choice = Integer.parseInt(sc.nextLine().trim());
            } catch (Exception e) {
                System.out.println("Invalid input. Try again.");
                continue;
            }

            switch (choice) {
                case 1 -> {
                    boolean ok = manager.generateTimetable();

                    if (ok) {
                        System.out.println("\n✔ Timetable Generated Successfully!");
                       // manager.getScheduled().forEach(System.out::println);

                        manager.printPrettyTimetable();
                        manager.printActualTimetable();
                    } else {
                        System.out.println("\n✖ Failed to generate a conflict-free timetable.");
                    }
                }
                case 2 -> {
                    List<String> clashes = manager.validateSchedule(manager.getScheduled());
                    if (clashes.isEmpty()) System.out.println("\n✔ No clashes found.");
                    else {
                        System.out.println("\n✖ VALIDATION CLASHES:");
                        clashes.forEach(System.out::println);
                    }
                }
                case 3 -> {
                    List<String> clashes = manager.validateSchedule(manager.getScheduled());
                    if (clashes.isEmpty()) System.out.println("\n✔ No clashes in timetable.");
                    else {
                        System.out.println("\n✖ LIST OF CLASHES:");
                        clashes.forEach(System.out::println);
                    }
                }
                case 4 -> {
                    System.out.print("Export as (CSV/TXT): ");
                    String type = sc.nextLine().trim().toLowerCase();
                    if (!type.equals("csv") && !type.equals("txt")) {
                        System.out.println("Invalid type! Defaulting to CSV.");
                        type = "csv";
                    }

                    new File("output").mkdirs();

                    Exporter exporter = ExporterFactory.getExporter(type);
                    if (exporter == null) {
                        System.out.println("ERROR: Exporter is NULL. Check ExporterFactory.");
                        continue;
                    }
                
 
                    String outTable = "output/timetable." + type;
                    String outClashes = "output/clashes.txt";

                    exporter.exportTimetable(manager.getScheduled(), outTable);
                    exporter.exportClashes(manager.validateSchedule(manager.getScheduled()), outClashes);

                    System.out.println("\n✔ Export Successful!");
                    System.out.println("Timetable saved to: " + new File(outTable).getAbsolutePath());
                    System.out.println("Clashes saved to: " + new File(outClashes).getAbsolutePath());
                }
                case 5 -> {
                    System.out.println("Exiting system... Goodbye!");
                    sc.close();
                    return;
                }
                default -> System.out.println("Invalid option. Try again.");
            }
        }
    }
}