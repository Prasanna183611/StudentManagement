    package Controller;

    import Entity.Course;
    import Entity.Student;
    import Enum.Department;
    import Enum.Status;

    import Repository.FacultyRepository;
    import Repository.ImplRepo.ImplFacultyRepository;
    import Service.CourseService;
    import Service.EnrollmentService;
    import Service.FacultyService;
    import Service.Implementation.ImplCourseService;
    import Service.Implementation.ImplEnrollmentService;
    import Service.Implementation.ImplFacultyService;
    import Service.Implementation.ImplStudentService;
    import Service.StudentService;
    import Util.EnumSelector;
    import Util.IdGenerator;
    import Util.Validator;

    import java.util.List;
    import java.util.Scanner;

    public class MainController {

        private static final Scanner scanner = new Scanner(System.in);

        private static final StudentService studentService = new ImplStudentService();
        private static final StudentController studentController= new StudentController(studentService);


        private static final FacultyService facultyService = new ImplFacultyService();
        private static final FacultyController facultyController = new FacultyController(facultyService);

        private static final CourseService courseService = new ImplCourseService();
        private static final CourseController courseController = new CourseController(facultyService, courseService);


        private static final EnrollmentService enrollmentService = new ImplEnrollmentService();
        private static final EnrollmentController enrollmentController = new EnrollmentController(enrollmentService);


        public static void startApplication() {

            while (true) {
                System.out.println("----------WELCOME TO STUDENT APPLICATION----------");
                System.out.println("1. Student Management");
                System.out.println("2. Course Management");
                System.out.println("3. Faculty Management");
                System.out.println("4. Enrollment");
                System.out.println("5. Exit");
                System.out.println("--------------------------------------------------");

                System.out.print("Choose your option to proceed: ");

                try {

                    int option = scanner.nextInt();
                    scanner.nextLine();

                    switch (option) {

                        case 1 -> studentController.studentManagement();

                        case 2 -> courseController.courseManagement();

                        case 3 -> facultyController.facultyManagement();

                        case 4 -> enrollmentController.enrollment();

                        case 5 -> {
                            System.out.println("----------PLEASE VISIT AGAIN---------");
                            System.out.println("CLOSING THE CONNECTION");
                            System.out.println("Exiting...");
                            return;
                        }

                        default ->
                                System.out.println("Invalid option selected.");
                    }

                } catch (Exception ex) {

                    System.out.println("Please enter a valid number.");
                    scanner.nextLine();
                }
            }
        }




    }