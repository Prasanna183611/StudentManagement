package Controller;

import Entity.Course;
import Entity.Faculty;
import Repository.FacultyRepository;
import Repository.ImplRepo.ImplFacultyRepository;
import Service.FacultyService;
import Service.Implementation.ImplFacultyService;
import Util.EnumSelector;
import Util.Validator;
import Enum.Department;

import java.util.List;
import java.util.Scanner;
import Repository.CourseRepository;
import Repository.ImplRepo.ImplCourseRepository;
import Service.CourseService;
import Service.Implementation.ImplCourseService;
import Exception.FacultyNotFound;


public class CourseController {

    private static Scanner scanner = new Scanner(System.in);

    private final CourseService courseService;

    private final FacultyService facultyService;

    public CourseController(FacultyService facultyService, CourseService courseService) {
        this.facultyService = facultyService;
        this.courseService = courseService;
    }
    public void courseManagement() {

        while (true) {

            System.out.println("----------COURSE MANAGEMENT----------");
            System.out.println("1. Add Course");
            System.out.println("2. Search Course");
            System.out.println("3. View All Courses");
            System.out.println("4. Back");
            System.out.println("-------------------------------------");

            System.out.print("Choose your option: ");

            try {

                int option = scanner.nextInt();
                scanner.nextLine();

                switch (option) {

                    case 1 -> addCourse();

                    case 2 -> searchCourseMenu();

                    case 3 -> viewAllCourses();

                    case 4 -> {
                        return;
                    }

                    default ->
                            System.out.println(
                                    "Invalid option selected."
                            );
                }

            } catch (Exception ex) {

                System.out.println(
                        "Please enter a valid number."
                );

                scanner.nextLine();
            }
        }
    }

    public void addCourse() {

        try {

            String courseCode = getValidCourseCode();

            System.out.print("Course Name: ");
            String courseName = scanner.nextLine();

            Department department =
                    EnumSelector.selectEnum(
                            Department.class,
                            "Select Department"
                    );

            int credits = getValidCredits();
            int capacity = getValidCapacity();

            Long facultyId = getValidFacultyId();

            Faculty faculty;

            try {
                faculty = facultyService.searchById(facultyId);
            } catch (FacultyNotFound ex) {
                System.out.println(ex.getMessage());
                return;
            }

            if (faculty.getFacultyDepartment() != department) {

                throw new RuntimeException(
                        "Faculty department mismatch. " +
                                "Faculty belongs to " + faculty.getFacultyDepartment()
                );
            }

            Course course = new Course(
                    courseCode,
                    courseName,
                    department,
                    credits,
                    facultyId,
                    capacity
            );

            Course savedCourse =
                    courseService.addCourse(course);

            if (faculty.getCourseIds() == null) {
                faculty.setCourseIds(new java.util.ArrayList<>());
            }

            faculty.getCourseIds()
                    .add(savedCourse.getCourseId());


            facultyService.addFaculty(faculty);


            System.out.println();
            System.out.println("Course Added Successfully");
            System.out.println(savedCourse);

        } catch (Exception ex) {

            System.out.println(ex.getMessage());
        }
    }

    private int getValidCredits() {

        while (true) {

            try {

                System.out.print(
                        "Course Credits (1-6): "
                );

                int credits =
                        scanner.nextInt();

                scanner.nextLine();

                if (credits >= 1 &&
                        credits <= 6) {

                    return credits;
                }

                System.out.println(
                        "Credits must be between 1 and 6."
                );

            } catch (Exception ex) {

                System.out.println(
                        "Please enter a valid number."
                );

                scanner.nextLine();
            }
        }
    }

    public void searchCourseMenu() {

        while (true) {

            System.out.println();
            System.out.println("----------SEARCH COURSE----------");
            System.out.println("1. Search By Id");
            System.out.println("2. Search By Course Code");
            System.out.println("3. Back");
            System.out.println("---------------------------------");

            System.out.print("Choose your option: ");

            try {

                int option = scanner.nextInt();
                scanner.nextLine();

                switch (option) {

                    case 1 -> searchCourseById();

                    case 2 -> searchCourseByCode();

                    case 3 -> {
                        return;
                    }

                    default ->
                            System.out.println(
                                    "Invalid option selected."
                            );
                }

            } catch (Exception ex) {

                System.out.println(
                        "Please enter a valid number."
                );

                scanner.nextLine();
            }
        }
    }

    public void searchCourseById() {

        try {

            System.out.print(
                    "Enter Course Id: "
            );

            Long courseId =
                    scanner.nextLong();

            scanner.nextLine();

            Course course =
                    courseService.searchById(
                            courseId
                    );

            System.out.println(course);

        } catch (Exception ex) {

            System.out.println(
                    ex.getMessage()
            );
        }
    }

    public void searchCourseByCode() {

        try {

            System.out.print(
                    "Enter Course Code: "
            );

            String courseCode =
                    scanner.nextLine();

            Course course =
                    courseService.searchByCode(
                            courseCode
                    );

            System.out.println(course);

        } catch (Exception ex) {

            System.out.println(
                    ex.getMessage()
            );
        }
    }


    public void viewAllCourses() {

        try {

            List<Course> courses =
                    courseService.courseDetails();

            System.out.println();
            System.out.println(
                    "========== COURSE LIST =========="
            );

            courses.forEach(
                    System.out::println
            );

            System.out.println(
                    "================================="
            );

        } catch (Exception ex) {

            System.out.println(
                    ex.getMessage()
            );
        }
    }


    private String getValidCourseCode() {

        while (true) {

            System.out.print(
                    "Course Code: "
            );

            String courseCode =
                    scanner.nextLine();


            if (Validator.isValidCourseCode(
                    courseCode)) {

                return courseCode.toUpperCase();
            }

            System.out.println(
                    "Invalid Course Code."
            );
        }
    }


    private int getValidCapacity() {

        while (true) {

            try {

                System.out.print(
                        "Course Capacity: "
                );

                int capacity =
                        scanner.nextInt();

                scanner.nextLine();

                if (capacity > 0) {
                    return capacity;
                }

                System.out.println(
                        "Capacity must be greater than zero."
                );

            } catch (Exception ex) {

                System.out.println(
                        "Please enter a valid number."
                );

                scanner.nextLine();
            }
        }
    }
    private Long getValidFacultyId() {

        while (true) {

            try {

                System.out.print("Faculty Id: ");
                Long id = scanner.nextLong();
                scanner.nextLine();

                if (id > 0) {
                    return id;
                }

                System.out.println("Faculty Id must be greater than 0.");

            } catch (Exception ex) {

                System.out.println("Invalid Faculty Id. Please enter a number.");
                scanner.nextLine();
            }
        }
    }
}
