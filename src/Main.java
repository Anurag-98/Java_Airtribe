import entity.Course;
import entity.Student;
import enums.EnrollmentStatus;
import services.CourseService;
import services.EnrollmentService;
import services.StudentService;
import ui.Menu;
import util.InputValidator;

import java.util.Scanner;

public class Main {

    private static final StudentService studentService = new StudentService();
    private static final CourseService courseService = new CourseService();
    private static final EnrollmentService enrollmentService =
            new EnrollmentService(studentService, courseService);

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        boolean running = true;

        while (running) {
            try {
                Menu.printMainMenu();
                int choice = InputValidator.readInt(sc.nextLine());

                switch (choice) {
                    case 1 -> studentMenu(sc);
                    case 2 -> courseMenu(sc);
                    case 3 -> enrollmentMenu(sc);
                    case 0 -> running = false;
                    default -> System.out.println("Invalid option");
                }

            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }

        System.out.println("Application closed.");
    }

    // ---------------- STUDENT ----------------

    private static void studentMenu(Scanner sc) {

        boolean back = false;

        while (!back) {
            try {
                System.out.println("\n--- Student Center ---");
                System.out.println("1. Add Student");
                System.out.println("2. View Students");
                System.out.println("3. Search Student");
                System.out.println("4. Deactivate Student");
                System.out.println("0. Back");

                int ch = InputValidator.readInt(sc.nextLine());

                switch (ch) {
                    case 1 -> {
                        System.out.print("First Name: ");
                        String fn = sc.nextLine();
                        InputValidator.validateNotEmpty(fn, "First Name");

                        System.out.print("Last Name: ");
                        String ln = sc.nextLine();

                        System.out.print("Email: ");
                        String email = sc.nextLine();

                        System.out.print("Batch: ");
                        String batch = sc.nextLine();

                        studentService.addStudent(new Student(fn, ln, email, batch, true));
                        System.out.println("Student added.");
                    }

                    case 2 -> studentService.listAllStudents();

                    case 3 -> {
                        System.out.print("Student ID: ");
                        studentService.getStudentById(InputValidator.readInt(sc.nextLine()));
                    }

                    case 4 -> {
                        System.out.print("Student ID: ");
                        studentService.deactivateStudent(InputValidator.readInt(sc.nextLine()));
                        System.out.println("Student deactivated.");
                    }

                    case 0 -> back = true;
                }

            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }
    }

    // ---------------- COURSE ----------------

    private static void courseMenu(Scanner sc) {

        boolean back = false;

        while (!back) {
            try {
                System.out.println("\n--- Course Center ---");
                System.out.println("1. Add Course");
                System.out.println("2. View Courses");
                System.out.println("3. Activate Course");
                System.out.println("4. Deactivate Course");
                System.out.println("0. Back");

                int ch = InputValidator.readInt(sc.nextLine());

                switch (ch) {
                    case 1 -> {
                        System.out.print("Name: ");
                        String name = sc.nextLine();

                        System.out.print("Description: ");
                        String desc = sc.nextLine();

                        System.out.print("Duration: ");
                        int d = InputValidator.readInt(sc.nextLine());

                        courseService.addCourse(new Course(name, desc, d, true));
                        System.out.println("Course added.");
                    }

                    case 2 -> courseService.viewAllCourses();

                    case 3 -> {
                        System.out.print("Course ID: ");
                        courseService.activateCourse(InputValidator.readInt(sc.nextLine()));
                    }

                    case 4 -> {
                        System.out.print("Course ID: ");
                        courseService.deactivateCourse(InputValidator.readInt(sc.nextLine()));
                    }

                    case 0 -> back = true;
                }

            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }
    }

    // ---------------- ENROLLMENT ----------------

    private static void enrollmentMenu(Scanner sc) {

        boolean back = false;

        while (!back) {
            try {
                System.out.println("\n--- Enrollment Center ---");
                System.out.println("1. Enroll Student");
                System.out.println("2. View Student Enrollments");
                System.out.println("3. Update Enrollment Status");
                System.out.println("0. Back");

                int ch = InputValidator.readInt(sc.nextLine());

                switch (ch) {
                    case 1 -> {
                        System.out.print("Student ID: ");
                        int s = InputValidator.readInt(sc.nextLine());

                        System.out.print("Course ID: ");
                        int c = InputValidator.readInt(sc.nextLine());

                        enrollmentService.enrollStudentInCourse(s, c);
                    }

                    case 2 -> {
                        System.out.print("Student ID: ");
                        enrollmentService.viewStudentEnrollments(
                                InputValidator.readInt(sc.nextLine()));
                    }

                    case 3 -> {
                        System.out.print("Enrollment ID: ");
                        int eid = InputValidator.readInt(sc.nextLine());

                        System.out.println("1. COMPLETE");
                        System.out.println("2. CANCEL");

                        int opt = InputValidator.readInt(sc.nextLine());

                        EnrollmentStatus status =
                                opt == 1 ? EnrollmentStatus.COMPLETED : EnrollmentStatus.CANCELLED;

                        enrollmentService.changeEnrollmentStatus(eid, status);
                    }

                    case 0 -> back = true;
                }

            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
