package Controller;

import Entity.Enrollment;
import Service.EnrollmentService;

import java.util.Scanner;

public class EnrollmentController {

    private static final Scanner scanner = new Scanner(System.in);

    private final EnrollmentService enrollmentService;

    public EnrollmentController(EnrollmentService enrollmentService) {
        this.enrollmentService = enrollmentService;
    }

    public void enrollment() {

        while (true) {

            System.out.println("----------ENROLLMENT MENU----------");
            System.out.println("1. Register Course");
            System.out.println("2. Drop Course");
            System.out.println("3. View Enrollment");
            System.out.println("4. View All Enrollments");
            System.out.println("5. Back");
            System.out.print("Choose option: ");

            try {

                int option = scanner.nextInt();
                scanner.nextLine();

                switch (option) {

                    case 1 -> registerCourse();
                    case 2 -> dropCourse();
                    case 3 -> viewEnrollment();
                    case 4 -> viewAll();
                    case 5 -> {
                        return;
                    }
                    default -> System.out.println("Invalid option");
                }

            } catch (Exception ex) {
                System.out.println("Invalid input");
                scanner.nextLine();
            }
        }
    }

    private void registerCourse() {

        try {
            System.out.print("Student Id: ");
            Long studentId = scanner.nextLong();

            System.out.print("Course Id: ");
            Long courseId = scanner.nextLong();


            Enrollment enrollment =
                    enrollmentService.registerCourse(studentId, courseId);

            System.out.println("Enrollment Successful");
            System.out.println(enrollment);

        } catch (Exception ex) {
            System.out.println(ex.getMessage());
        }
    }

    private void dropCourse() {

        try {
            System.out.print("Student Id: ");
            Long studentId = scanner.nextLong();

            System.out.print("Course Id to drop: ");
            Long courseId = scanner.nextLong();

            Enrollment enrollment =
                    enrollmentService.dropCourse(studentId, courseId);

            System.out.println("Course dropped successfully");
            System.out.println(enrollment);

        } catch (Exception ex) {
            System.out.println(ex.getMessage());
        }
    }

    private void viewEnrollment() {

        try {
            System.out.print("Student Id: ");
            Long studentId = scanner.nextLong();

            Enrollment enrollment =
                    enrollmentService.getEnrollmentByStudentId(studentId);

            System.out.println(enrollment);

        } catch (Exception ex) {
            System.out.println(ex.getMessage());
        }
    }

    private void viewAll() {

        enrollmentService.getAllEnrollments()
                .forEach(System.out::println);
    }
}