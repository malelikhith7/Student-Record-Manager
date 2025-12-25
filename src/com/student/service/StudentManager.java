package com.student.service;

import com.student.model.Student;
import java.io.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/**
 * Handles the logic for student records using DSA concepts.
 */
public class StudentManager {
    private List<Student> students;
    private static final String FILE_PATH = "students.dat";

    public StudentManager() {
        this.students = new ArrayList<>();
        loadFromFile();
    }

    // 1. Add Student (O(1) normally, O(N) to check duplicates)
    public boolean addStudent(int rollNumber, String name, double marks) {
        for (Student s : students) {
            if (s.getRollNumber() == rollNumber) {
                return false; // Duplicate found
            }
        }
        students.add(new Student(rollNumber, name, marks));
        return true;
    }

    // 2. Display All
    public List<Student> getAllStudents() {
        return students;
    }

    // 3. Search Student (Linear Search - O(N))
    public Student searchByName(String name) {
        for (Student s : students) {
            if (s.getName().equalsIgnoreCase(name)) {
                return s;
            }
        }
        return null;
    }

    // Search Student (Linear Search by Roll Number - O(N))
    public Student searchByRoll(int roll) {
        for (Student s : students) {
            if (s.getRollNumber() == roll) {
                return s;
            }
        }
        return null;
    }

    // 4. Sort Students (DSA Feature - Selection Sort implemented for demonstration)
    public void sortByMarksDescending() {
        int n = students.size();
        for (int i = 0; i < n - 1; i++) {
            int maxIdx = i;
            for (int j = i + 1; j < n; j++) {
                if (students.get(j).getMarks() > students.get(maxIdx).getMarks()) {
                    maxIdx = j;
                }
            }
            // Swap
            Student temp = students.get(maxIdx);
            students.set(maxIdx, students.get(i));
            students.set(i, temp);
        }
    }

    public void sortByName() {
        students.sort(Comparator.comparing(Student::getName));
    }

    // 5. Update Student
    public boolean updateStudent(int roll, String newName, double newMarks) {
        Student s = searchByRoll(roll);
        if (s != null) {
            s.setName(newName);
            s.setMarks(newMarks);
            return true;
        }
        return false;
    }

    // 6. Delete Student
    public boolean deleteStudent(int roll) {
        Student s = searchByRoll(roll);
        if (s != null) {
            students.remove(s);
            return true;
        }
        return false;
    }

    // 7. File Handling: Save Data
    public void saveToFile() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_PATH))) {
            oos.writeObject(students);
        } catch (IOException e) {
            System.err.println("Error saving data: " + e.getMessage());
        }
    }

    // 8. File Handling: Load Data
    @SuppressWarnings("unchecked")
    private void loadFromFile() {
        File file = new File(FILE_PATH);
        if (!file.exists()) return;
        
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_PATH))) {
            students = (List<Student>) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Error loading data: " + e.getMessage());
        }
    }

    // 9. Ranking System (Top 3)
    public List<Student> getTopStudents(int k) {
        sortByMarksDescending();
        List<Student> top = new ArrayList<>();
        for (int i = 0; i < Math.min(k, students.size()); i++) {
            top.add(students.get(i));
        }
        return top;
    }
}
