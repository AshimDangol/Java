package com.globaljobsnepal.pcps;

import com.globaljobsnepal.pcps.model.Student;
import com.globaljobsnepal.pcps.model.Teacher;
import com.globaljobsnepal.pcps.service.StudentService;
import com.globaljobsnepal.pcps.service.TeacherService;

import java.util.List;
import java.util.Scanner;

/**
 * Main class is the entry point for the Student Management System.
 * It provides a console-based menu for managing both Student and
 * Teacher records using CRUD operations via JDBC.
 */
public class Main {

    // Service objects for student and teacher database operations
    private static final StudentService studentService = new StudentService();
    private static final TeacherService teacherService = new TeacherService();
    // Scanner for reading user input from the console
    private static final Scanner scanner = new Scanner(System.in);

    /**
     * Main method - displays the top-level menu and routes to
     * Student or Teacher management sub-menus.
     */
    public static void main(String[] args) throws Exception {
        // Infinite loop until user chooses to exit
        while (true) {
            // Display main menu options
            System.out.println("\n--- Management System ---");
            System.out.println("1. Student Management");
            System.out.println("2. Teacher Management");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");

            // Read and parse user choice
            int choice;
            try {
                choice = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
                continue;
            }

            // Route to the selected management section
            switch (choice) {
                case 1 -> studentMenu();
                case 2 -> teacherMenu();
                case 3 -> {
                    System.out.println("Exiting... Goodbye!");
                    return;
                }
                default -> System.out.println("Invalid choice. Try again.");
            }
        }
    }

    /**
     * Displays the Student Management sub-menu with CRUD options.
     * Loops until user chooses to go back to the main menu.
     */
    private static void studentMenu() throws Exception {
        while (true) {
            System.out.println("\n--- Student Management ---");
            System.out.println("1. Add Student");
            System.out.println("2. List All Students");
            System.out.println("3. Get Student by ID");
            System.out.println("4. Delete Student by ID");
            System.out.println("5. Update Student");
            System.out.println("6. Back to Main Menu");
            System.out.print("Enter your choice: ");

            int choice;
            try {
                choice = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input.");
                continue;
            }

            switch (choice) {
                case 1 -> addStudent();
                case 2 -> listAllStudents();
                case 3 -> getStudentById();
                case 4 -> deleteStudent();
                case 5 -> updateStudent();
                case 6 -> { return; }
                default -> System.out.println("Invalid choice. Try again.");
            }
        }
    }

    /**
     * Displays the Teacher Management sub-menu with CRUD options.
     * Loops until user chooses to go back to the main menu.
     */
    private static void teacherMenu() throws Exception {
        while (true) {
            System.out.println("\n--- Teacher Management ---");
            System.out.println("1. Add Teacher");
            System.out.println("2. List All Teachers");
            System.out.println("3. Get Teacher by ID");
            System.out.println("4. Delete Teacher by ID");
            System.out.println("5. Update Teacher");
            System.out.println("6. Back to Main Menu");
            System.out.print("Enter your choice: ");

            int choice;
            try {
                choice = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input.");
                continue;
            }

            switch (choice) {
                case 1 -> addTeacher();
                case 2 -> listAllTeachers();
                case 3 -> getTeacherById();
                case 4 -> deleteTeacher();
                case 5 -> updateTeacher();
                case 6 -> { return; }
                default -> System.out.println("Invalid choice. Try again.");
            }
        }
    }

    // ========== Student Operations ==========

    /**
     * Prompts user for student details and inserts a new student record.
     */
    private static void addStudent() throws Exception {
        System.out.print("Enter full name: ");
        String name = scanner.nextLine().trim();
        System.out.print("Enter email: ");
        String email = scanner.nextLine().trim();
        System.out.print("Enter address: ");
        String address = scanner.nextLine().trim();
        System.out.print("Enter phone number: ");
        String phone = scanner.nextLine().trim();

        // Create Student with id=0 (DB auto-generates it)
        Student student = new Student(0, name, email, address, phone);
        studentService.insertStudent(student);
    }

    /**
     * Fetches and displays all student records from the database.
     */
    private static void listAllStudents() throws Exception {
        List<Student> list = studentService.getAllStudents();
        if (list.isEmpty()) {
            System.out.println("No students found.");
            return;
        }
        System.out.println("\n--- All Students ---");
        for (Student s : list) {
            System.out.println(s);
        }
    }

    /**
     * Prompts for a student ID and displays the matching record.
     */
    private static void getStudentById() throws Exception {
        System.out.print("Enter student ID: ");
        int id;
        try {
            id = Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Invalid ID.");
            return;
        }

        Student student = studentService.getStudentById(id);
        if (student != null) {
            System.out.println(student);
        } else {
            System.out.println("Student with ID " + id + " not found.");
        }
    }

    /**
     * Prompts for a student ID and deletes the matching record.
     */
    private static void deleteStudent() throws Exception {
        System.out.print("Enter student ID to delete: ");
        int id;
        try {
            id = Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Invalid ID.");
            return;
        }

        studentService.deleteStudent(id);
    }

    /**
     * Prompts for a student ID and updates the matching record.
     * Shows current values and allows user to keep them by pressing Enter.
     */
    private static void updateStudent() throws Exception {
        System.out.print("Enter student ID to update: ");
        int id;
        try {
            id = Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Invalid ID.");
            return;
        }

        // Fetch existing student to show current values
        Student existing = studentService.getStudentById(id);
        if (existing == null) {
            System.out.println("Student with ID " + id + " not found.");
            return;
        }

        // Display current details and prompt for new values
        System.out.println("Current details: " + existing);
        System.out.println("Enter new values (leave blank to keep current):");

        System.out.print("Full name [" + existing.getFullName() + "]: ");
        String name = scanner.nextLine().trim();
        if (name.isEmpty()) name = existing.getFullName();

        System.out.print("Email [" + existing.getEmail() + "]: ");
        String email = scanner.nextLine().trim();
        if (email.isEmpty()) email = existing.getEmail();

        System.out.print("Address [" + existing.getAddress() + "]: ");
        String address = scanner.nextLine().trim();
        if (address.isEmpty()) address = existing.getAddress();

        System.out.print("Phone number [" + existing.getPhoneNumber() + "]: ");
        String phone = scanner.nextLine().trim();
        if (phone.isEmpty()) phone = existing.getPhoneNumber();

        // Create updated Student object and call service
        Student updated = new Student(id, name, email, address, phone);
        studentService.updateStudent(updated);
    }

    // ========== Teacher Operations ==========

    /**
     * Prompts user for teacher details and inserts a new teacher record.
     */
    private static void addTeacher() throws Exception {
        System.out.print("Enter full name: ");
        String name = scanner.nextLine().trim();
        System.out.print("Enter email: ");
        String email = scanner.nextLine().trim();
        System.out.print("Enter address: ");
        String address = scanner.nextLine().trim();
        System.out.print("Enter phone number: ");
        String phone = scanner.nextLine().trim();

        // Create Teacher with id=0 (DB auto-generates it)
        Teacher teacher = new Teacher(0, name, email, address, phone);
        teacherService.insertTeacher(teacher);
    }

    /**
     * Fetches and displays all teacher records from the database.
     */
    private static void listAllTeachers() throws Exception {
        List<Teacher> list = teacherService.getAllTeachers();
        if (list.isEmpty()) {
            System.out.println("No teachers found.");
            return;
        }
        System.out.println("\n--- All Teachers ---");
        for (Teacher t : list) {
            System.out.println(t);
        }
    }

    /**
     * Prompts for a teacher ID and displays the matching record.
     */
    private static void getTeacherById() throws Exception {
        System.out.print("Enter teacher ID: ");
        int id;
        try {
            id = Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Invalid ID.");
            return;
        }

        Teacher teacher = teacherService.getTeacherById(id);
        if (teacher != null) {
            System.out.println(teacher);
        } else {
            System.out.println("Teacher with ID " + id + " not found.");
        }
    }

    /**
     * Prompts for a teacher ID and deletes the matching record.
     */
    private static void deleteTeacher() throws Exception {
        System.out.print("Enter teacher ID to delete: ");
        int id;
        try {
            id = Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Invalid ID.");
            return;
        }

        teacherService.deleteTeacher(id);
    }

    /**
     * Prompts for a teacher ID and updates the matching record.
     * Shows current values and allows user to keep them by pressing Enter.
     */
    private static void updateTeacher() throws Exception {
        System.out.print("Enter teacher ID to update: ");
        int id;
        try {
            id = Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Invalid ID.");
            return;
        }

        // Fetch existing teacher to show current values
        Teacher existing = teacherService.getTeacherById(id);
        if (existing == null) {
            System.out.println("Teacher with ID " + id + " not found.");
            return;
        }

        // Display current details and prompt for new values
        System.out.println("Current details: " + existing);
        System.out.println("Enter new values (leave blank to keep current):");

        System.out.print("Full name [" + existing.getFullName() + "]: ");
        String name = scanner.nextLine().trim();
        if (name.isEmpty()) name = existing.getFullName();

        System.out.print("Email [" + existing.getEmail() + "]: ");
        String email = scanner.nextLine().trim();
        if (email.isEmpty()) email = existing.getEmail();

        System.out.print("Address [" + existing.getAddress() + "]: ");
        String address = scanner.nextLine().trim();
        if (address.isEmpty()) address = existing.getAddress();

        System.out.print("Phone number [" + existing.getPhoneNumber() + "]: ");
        String phone = scanner.nextLine().trim();
        if (phone.isEmpty()) phone = existing.getPhoneNumber();

        // Create updated Teacher object and call service
        Teacher updated = new Teacher(id, name, email, address, phone);
        teacherService.updateTeacher(updated);
    }
}
