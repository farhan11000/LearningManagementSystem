package com.lms;

import com.lms.services.*;
import com.lms.models.*;
import com.lms.exceptions.*;
import java.util.Scanner;
import java.util.List;

public class Main {
    private static UserService userService = new UserService();
    private static CourseService courseService = new CourseService();
    private static EnrollmentService enrollmentService = new EnrollmentService();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("=== Learning Management System ===");
        System.out.println("Developed by: Mushtaque Ali, Farhan Ali, Haseeb");
        
        while (true) {
            displayMainMenu();
            try {
                int choice = Integer.parseInt(scanner.nextLine());
                handleMenuChoice(choice);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private static void displayMainMenu() {
        System.out.println("\n=== Main Menu ===");
        System.out.println("1. User Management");
        System.out.println("2. Course Management");
        System.out.println("3. Enrollment Management");
        System.out.println("4. Exit");
        System.out.print("Enter your choice: ");
    }

    private static void handleMenuChoice(int choice) throws Exception {
        switch (choice) {
            case 1:
                userManagementMenu();
                break;
            case 2:
                courseManagementMenu();
                break;
            case 3:
                enrollmentManagementMenu();
                break;
            case 4:
                System.out.println("Thank you for using LMS!");
                System.exit(0);
                break;
            default:
                System.out.println("Invalid choice. Please try again.");
        }
    }

    private static void userManagementMenu() throws Exception {
        System.out.println("\n=== User Management ===");
        System.out.println("1. Add Student");
        System.out.println("2. Add Instructor");
        System.out.println("3. View All Users");
        System.out.println("4. Update User");
        System.out.println("5. Delete User");
        System.out.println("6. Back to Main Menu");
        System.out.print("Enter your choice: ");

        int choice = Integer.parseInt(scanner.nextLine());
        
        switch (choice) {
            case 1:
                addStudent();
                break;
            case 2:
                addInstructor();
                break;
            case 3:
                viewAllUsers();
                break;
            case 4:
                updateUser();
                break;
            case 5:
                deleteUser();
                break;
            case 6:
                return;
            default:
                System.out.println("Invalid choice.");
        }
    }

    private static void addStudent() throws Exception {
        System.out.print("Enter student ID: ");
        String id = scanner.nextLine();
        System.out.print("Enter name: ");
        String name = scanner.nextLine();
        System.out.print("Enter email: ");
        String email = scanner.nextLine();
        System.out.print("Enter major: ");
        String major = scanner.nextLine();

        Student student = new Student(id, name, email, major);
        userService.addUser(student);
        System.out.println("Student added successfully!");
    }

    private static void addInstructor() throws Exception {
        System.out.print("Enter instructor ID: ");
        String id = scanner.nextLine();
        System.out.print("Enter name: ");
        String name = scanner.nextLine();
        System.out.print("Enter email: ");
        String email = scanner.nextLine();
        System.out.print("Enter department: ");
        String department = scanner.nextLine();

        Instructor instructor = new Instructor(id, name, email, department);
        userService.addUser(instructor);
        System.out.println("Instructor added successfully!");
    }

    private static void viewAllUsers() {
        List<User> users = userService.getAllUsers();
        if (users.isEmpty()) {
            System.out.println("No users found.");
            return;
        }

        System.out.println("\n=== All Users ===");
        for (User user : users) {
            System.out.println(user.getDisplayInfo());
            System.out.println("---");
        }
    }

    private static void updateUser() throws Exception {
        System.out.print("Enter user ID to update: ");
        String id = scanner.nextLine();
        System.out.print("Enter new name: ");
        String name = scanner.nextLine();
        System.out.print("Enter new email: ");
        String email = scanner.nextLine();

        userService.updateUser(id, name, email);
        System.out.println("User updated successfully!");
    }

    private static void deleteUser() throws Exception {
        System.out.print("Enter user ID to delete: ");
        String id = scanner.nextLine();
        userService.deleteUser(id);
        System.out.println("User deleted successfully!");
    }

    private static void courseManagementMenu() throws Exception {
        System.out.println("\n=== Course Management ===");
        System.out.println("1. Add Course");
        System.out.println("2. View All Courses");
        System.out.println("3. Update Course");
        System.out.println("4. Delete Course");
        System.out.println("5. Back to Main Menu");
        System.out.print("Enter your choice: ");

        int choice = Integer.parseInt(scanner.nextLine());
        
        switch (choice) {
            case 1:
                addCourse();
                break;
            case 2:
                viewAllCourses();
                break;
            case 3:
                updateCourse();
                break;
            case 4:
                deleteCourse();
                break;
            case 5:
                return;
            default:
                System.out.println("Invalid choice.");
        }
    }

    private static void addCourse() throws Exception {
        System.out.print("Enter course ID: ");
        String id = scanner.nextLine();
        System.out.print("Enter course name: ");
        String name = scanner.nextLine();
        System.out.print("Enter description: ");
        String description = scanner.nextLine();
        System.out.print("Enter credits: ");
        int credits = Integer.parseInt(scanner.nextLine());

        Course course = new Course(id, name, description, credits);
        courseService.addCourse(course);
        System.out.println("Course added successfully!");
    }

    private static void viewAllCourses() {
        List<Course> courses = courseService.getAllCourses();
        if (courses.isEmpty()) {
            System.out.println("No courses found.");
            return;
        }

        System.out.println("\n=== All Courses ===");
        for (Course course : courses) {
            System.out.println(course.getDisplayInfo());
            System.out.println("---");
        }
    }

    private static void updateCourse() throws Exception {
        System.out.print("Enter course ID to update: ");
        String id = scanner.nextLine();
        System.out.print("Enter new course name: ");
        String name = scanner.nextLine();
        System.out.print("Enter new description: ");
        String description = scanner.nextLine();
        System.out.print("Enter new credits: ");
        int credits = Integer.parseInt(scanner.nextLine());

        courseService.updateCourse(id, name, description, credits);
        System.out.println("Course updated successfully!");
    }

    private static void deleteCourse() throws Exception {
        System.out.print("Enter course ID to delete: ");
        String id = scanner.nextLine();
        courseService.deleteCourse(id);
        System.out.println("Course deleted successfully!");
    }

    private static void enrollmentManagementMenu() throws Exception {
        System.out.println("\n=== Enrollment Management ===");
        System.out.println("1. Enroll Student");
        System.out.println("2. View Student Enrollments");
        System.out.println("3. View Course Enrollments");
        System.out.println("4. Unenroll Student");
        System.out.println("5. Back to Main Menu");
        System.out.print("Enter your choice: ");

        int choice = Integer.parseInt(scanner.nextLine());
        
        switch (choice) {
            case 1:
                enrollStudent();
                break;
            case 2:
                viewStudentEnrollments();
                break;
            case 3:
                viewCourseEnrollments();
                break;
            case 4:
                unenrollStudent();
                break;
            case 5:
                return;
            default:
                System.out.println("Invalid choice.");
        }
    }

    private static void enrollStudent() throws Exception {
        System.out.print("Enter student ID: ");
        String studentId = scanner.nextLine();
        System.out.print("Enter course ID: ");
        String courseId = scanner.nextLine();

        enrollmentService.enrollStudent(studentId, courseId);
        System.out.println("Student enrolled successfully!");
    }

    private static void viewStudentEnrollments() throws Exception {
        System.out.print("Enter student ID: ");
        String studentId = scanner.nextLine();
        
        List<Enrollment> enrollments = enrollmentService.getStudentEnrollments(studentId);
        if (enrollments.isEmpty()) {
            System.out.println("No enrollments found for this student.");
            return;
        }

        System.out.println("\n=== Student Enrollments ===");
        for (Enrollment enrollment : enrollments) {
            System.out.println(enrollment.getDisplayInfo());
            System.out.println("---");
        }
    }

    private static void viewCourseEnrollments() throws Exception {
        System.out.print("Enter course ID: ");
        String courseId = scanner.nextLine();
        
        List<Enrollment> enrollments = enrollmentService.getCourseEnrollments(courseId);
        if (enrollments.isEmpty()) {
            System.out.println("No enrollments found for this course.");
            return;
        }

        System.out.println("\n=== Course Enrollments ===");
        for (Enrollment enrollment : enrollments) {
            System.out.println(enrollment.getDisplayInfo());
            System.out.println("---");
        }
    }

    private static void unenrollStudent() throws Exception {
        System.out.print("Enter student ID: ");
        String studentId = scanner.nextLine();
        System.out.print("Enter course ID: ");
        String courseId = scanner.nextLine();

        enrollmentService.unenrollStudent(studentId, courseId);
        System.out.println("Student unenrolled successfully!");
    }
}