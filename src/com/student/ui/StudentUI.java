package com.student.ui;

import com.student.model.Student;
import com.student.service.StudentManager;
import java.util.List;
import java.util.Scanner;

public class StudentUI {
    private static final StudentManager manager = new StudentManager();
    private static final Scanner scanner = new Scanner(System.in);

    public static void start() {
        while (true) {
            System.out.println("\n--- 🎓 Student Record Manager ---");
            System.out.println("1. Add Student");
            System.out.println("2. Display All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Sort Records");
            System.out.println("5. Update Student");
            System.out.println("6. Delete Student");
            System.out.println("7. View Top 3 Students");
            System.out.println("8. Exit");
            System.out.print("Choose an option: ");

            String choiceInput = scanner.nextLine();
            int choice;
            try {
                choice = Integer.parseInt(choiceInput);
            } catch (NumberFormatException e) {
                System.out.println("❌ Invalid input! Please enter a number.");
                continue;
            }

            switch (choice) {
                case 1 -> addStudent();
                case 2 -> displayStudents(manager.getAllStudents());
                case 3 -> searchStudent();
                case 4 -> sortRecords();
                case 5 -> updateStudent();
                case 6 -> deleteStudent();
                case 7 -> displayStudents(manager.getTopStudents(3));
                case 8 -> {
                    manager.saveToFile();
                    System.out.println("🚀 Data saved. Goodbye!");
                    return;
                }
                default -> System.out.println("❌ Invalid option!");
            }
        }
    }

    private static void addStudent() {
        try {
            System.out.print("Enter Roll Number: ");
            int roll = Integer.parseInt(scanner.nextLine());
            System.out.print("Enter Name: ");
            String name = scanner.nextLine();
            System.out.print("Enter Marks (0-100): ");
            double marks = Double.parseDouble(scanner.nextLine());

            if (marks < 0 || marks > 100) {
                System.out.println("❌ Marks must be between 0 and 100.");
                return;
            }

            if (manager.addStudent(roll, name, marks)) {
                System.out.println("✅ Student added successfully!");
            } else {
                System.out.println("❌ Error: Duplicate Roll Number!");
            }
        } catch (NumberFormatException e) {
            System.out.println("❌ Invalid input for numeric field.");
        }
    }

    private static void displayStudents(List<Student> students) {
        if (students.isEmpty()) {
            System.out.println("📂 No records found.");
            return;
        }
        System.out.println("\n+" + "-".repeat(57) + "+");
        System.out.println("| Roll No    | Name                 | Marks      | Grade |");
        System.out.println("+" + "-".repeat(57) + "+");
        for (Student s : students) {
            System.out.println(s);
        }
        System.out.println("+" + "-".repeat(57) + "+");
    }

    private static void searchStudent() {
        System.out.println("1. Search by Roll Number");
        System.out.println("2. Search by Name");
        System.out.print("Choice: ");
        String choice = scanner.nextLine();

        if (choice.equals("1")) {
            System.out.print("Enter Roll Number: ");
            int roll = Integer.parseInt(scanner.nextLine());
            Student s = manager.searchByRoll(roll);
            printResult(s);
        } else if (choice.equals("2")) {
            System.out.print("Enter Name: ");
            String name = scanner.nextLine();
            Student s = manager.searchByName(name);
            printResult(s);
        }
    }

    private static void printResult(Student s) {
        if (s != null) {
            System.out.println("\n✅ Student Found:");
            System.out.println(s);
        } else {
            System.out.println("❌ Student not found.");
        }
    }

    private static void sortRecords() {
        System.out.println("1. Sort by Marks (High to Low)");
        System.out.println("2. Sort by Name (A-Z)");
        System.out.print("Choice: ");
        String choice = scanner.nextLine();

        if (choice.equals("1")) {
            manager.sortByMarksDescending();
            System.out.println("✅ Records sorted by Marks.");
        } else if (choice.equals("2")) {
            manager.sortByName();
            System.out.println("✅ Records sorted by Name.");
        }
        displayStudents(manager.getAllStudents());
    }

    private static void updateStudent() {
        try {
            System.out.print("Enter Roll Number to update: ");
            int roll = Integer.parseInt(scanner.nextLine());
            System.out.print("Enter New Name: ");
            String name = scanner.nextLine();
            System.out.print("Enter New Marks: ");
            double marks = Double.parseDouble(scanner.nextLine());

            if (manager.updateStudent(roll, name, marks)) {
                System.out.println("✅ Record updated.");
            } else {
                System.out.println("❌ Student not found.");
            }
        } catch (NumberFormatException e) {
            System.out.println("❌ Invalid input.");
        }
    }

    private static void deleteStudent() {
        try {
            System.out.print("Enter Roll Number to delete: ");
            int roll = Integer.parseInt(scanner.nextLine());
            if (manager.deleteStudent(roll)) {
                System.out.println("✅ Record deleted.");
            } else {
                System.out.println("❌ Student not found.");
            }
        } catch (NumberFormatException e) {
            System.out.println("❌ Invalid input.");
        }
    }

    public static void main(String[] args) {
        start();
    }
}
