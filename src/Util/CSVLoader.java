package Util;

import model.Course;
import model.Faculty;
import model.Room;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;

public class CSVLoader {

    // courses.csv expected columns:
    // courseId,courseName,facultyId,durationSlots,enrolledGroup,expectedStudents
    public static List<Course> loadCourses(String path) {
        List<Course> list = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            String line;
            boolean first = true;
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) continue;
                String[] parts = splitCsv(line);
                if (first) {
                    // if header row detected, skip it
                    if (isHeader(parts, "courseId","courseName")) { first = false; continue; }
                    first = false;
                }
                if (parts.length < 6) continue;
                String id = parts[0].trim();
                String name = parts[1].trim();
                String facultyId = parts[2].trim();
                int duration = Integer.parseInt(parts[3].trim());
                String group = parts[4].trim();
                int expected = Integer.parseInt(parts[5].trim());
                list.add(new Course(id, name, facultyId, group, expected, duration));
            }
        } catch (Exception e) {
            System.out.println("Failed to load courses: " + e.getMessage());
        }
        return list;
    }

    // rooms.csv expected: roomId,capacity
    public static List<Room> loadRooms(String path) {
        List<Room> list = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            String line;
            boolean first = true;
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) continue;
                String[] parts = splitCsv(line);
                if (first) {
                    if (isHeader(parts, "roomId","capacity")) { first = false; continue; }
                    first = false;
                }
                if (parts.length < 2) continue;
                String id = parts[0].trim();
                int cap = Integer.parseInt(parts[1].trim());
                list.add(new Room(id, cap));
            }
        } catch (Exception e) {
            System.out.println("Failed to load rooms: " + e.getMessage());
        }
        return list;
    }

    // faculty.csv expected: facultyId,facultyName
    public static List<Faculty> loadFaculty(String path) {
        List<Faculty> list = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            String line;
            boolean first = true;
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) continue;
                String[] parts = splitCsv(line);
                if (first) {
                    if (isHeader(parts, "facultyId","facultyName")) { first = false; continue; }
                    first = false;
                }
                if (parts.length < 2) continue;
                list.add(new Faculty(parts[0].trim(), parts[1].trim()));
            }
        } catch (Exception e) {
            System.out.println("Failed to load faculty: " + e.getMessage());
        }
        return list;
    }

    // small CSV helper
    private static String[] splitCsv(String line) {
        // simple split that handles basic CSV without embedded commas
        return line.split("\\s*,\\s*");
    }

    private static boolean isHeader(String[] parts, String a, String b) {
        if (parts.length < 2) return false;
        String p0 = parts[0].toLowerCase();
        String p1 = parts[1].toLowerCase();
        return p0.contains(a.toLowerCase()) || p1.contains(b.toLowerCase());
    }
}