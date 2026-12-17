package com.student;

import com.student.dao.StudentDAO;
import com.student.model.Student;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class StudentMenu {
    private static final Scanner sc = new Scanner(System.in);
    private static final StudentDAO dao = new StudentDAO();

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n===== Student Management =====");
            System.out.println("1. Add student");
            System.out.println("2. View all students");
            System.out.println("3. Search by ID or roll number");
            System.out.println("4. Update course / city");
            System.out.println("5. Delete student");
            System.out.println("6. Exit");
            System.out.print("Choice: ");

            try {
                switch (sc.nextLine().trim()) {
                    case "1" -> add();
                    case "2" -> viewAll();
                    case "3" -> search();
                    case "4" -> update();
                    case "5" -> delete();
                    case "6" -> {
                        System.out.println("Bye!");
                        return;
                    }
                    default -> System.out.println("Invalid choice.");
                }
            } catch (SQLException e) {
                System.out.println("Database error: " + e.getMessage());
            }
        }
    }

    private static void add() throws SQLException {
        String rollNo = read("Roll No: ");
        if (dao.rollExists(rollNo)) {
            System.out.println("Roll number " + rollNo + " already exists.");
            return;
        }
        dao.add(rollNo, read("Name: "), read("Course: "), read("City: "));
        System.out.println("Student added.");
    }

    private static void viewAll() throws SQLException {
        List<Student> list = dao.findAll();
        if (list.isEmpty()) {
            System.out.println("No students found.");
            return;
        }
        System.out.printf("%-4s %-8s %-20s %-10s %-12s%n", "ID", "Roll", "Name", "Course", "City");
        for (Student s : list) System.out.println(s);
    }

    private static void search() throws SQLException {
        Student s = dao.find(read("Enter ID or roll number: "));
        System.out.println(s == null ? "Student not found." : s);
    }

    private static void update() throws SQLException {
        int id = readInt("Student ID: ");
        int rows = dao.updateCourseCity(id, read("New course: "), read("New city: "));
        System.out.println(rows > 0 ? "Student updated." : "Student not found.");
    }

    private static void delete() throws SQLException {
        int rows = dao.delete(readInt("Student ID: "));
        System.out.println(rows > 0 ? "Student deleted." : "Student not found.");
    }

    private static String read(String label) {
        while (true) {
            System.out.print(label);
            String value = sc.nextLine().trim();
            if (!value.isEmpty()) return value;
            System.out.println("This field is required.");
        }
    }

    private static int readInt(String label) {
        while (true) {
            try {
                return Integer.parseInt(read(label));
            } catch (NumberFormatException e) {
                System.out.println("Please enter a number.");
            }
        }
    }
}
