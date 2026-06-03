package Controller;

import Entity.Student;
import Repository.ImplRepo.ImplStudentRepository;
import Repository.StudentRepository;
import Service.Implementation.ImplStudentService;
import Service.StudentService;
import Util.EnumSelector;
import Util.IdGenerator;
import Util.Validator;
import Enum.Department;
import Enum.Status;
import java.util.List;
import java.util.Scanner;

public class StudentController {

    private final Scanner scanner = new Scanner(System.in);

    private final StudentService studentService;

    public StudentController(StudentService studentService){
        this.studentService = studentService;

    }


    public void studentManagement() {

        while (true) {
            System.out.println("----------STUDENT MANAGEMENT----------");
            System.out.println("1. Add Student");
            System.out.println("2. Search Student");
            System.out.println("3. View All Students");
            System.out.println("4. Back");
            System.out.println("--------------------------------------");

            System.out.print("Choose your option: ");

            try {

                int option = scanner.nextInt();
                scanner.nextLine();

                switch (option) {

                    case 1 -> addStudent();

                    case 2 -> searchStudentMenu();

                    case 3 -> viewAllStudents();

                    case 4 -> {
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

    public void addStudent() {

        try {

            System.out.print("Student Name: ");
            String name = scanner.nextLine();


            String email = getValidEmail();


            String phone = getValidPhone();

            System.out.print("Academic Year: ");
            String academicYear = scanner.nextLine();

            Department department =
                    EnumSelector.selectEnum(Department.class,
                            "Select Department");

            Student student = new Student(
                    name,
                    email,
                    phone,
                    academicYear,
                    department,
                    Status.ACTIVE
            );

            student.setStudentId(
                    IdGenerator.generateStudentId()
            );

            Student savedStudent =
                    studentService.addStudent(student);

            System.out.println();
            System.out.println("Student Added Successfully");
            System.out.println(savedStudent);

        } catch (Exception ex) {

            System.out.println(ex.getMessage());
        }
    }

    public void searchStudentMenu() {

        while (true) {

            System.out.println();
            System.out.println("----------SEARCH STUDENT----------");
            System.out.println("1. Search By Id");
            System.out.println("2. Search By Name");
            System.out.println("3. Search By Email");
            System.out.println("4. Back");
            System.out.println("----------------------------------");

            System.out.print("Choose your option: ");

            try {

                int option = scanner.nextInt();
                scanner.nextLine();

                switch (option) {

                    case 1 -> searchStudentById();

                    case 2 -> searchStudentByName();

                    case 3 -> searchStudentByEmail();

                    case 4 -> {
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

    public void searchStudentById() {

        try {

            System.out.print("Enter Student Id: ");

            Long id = scanner.nextLong();
            scanner.nextLine();

            Student student =
                    studentService.searchById(id);

            System.out.println(student);

        } catch (Exception ex) {

            System.out.println(ex.getMessage());
        }
    }

    public void searchStudentByName() {

        try {

            System.out.print("Enter Student Name: ");

            String name = scanner.nextLine();

            Student student =
                    studentService.searchByName(name);

            System.out.println(student);

        } catch (Exception ex) {

            System.out.println(ex.getMessage());
        }
    }

    public void searchStudentByEmail() {

        try {

            System.out.print("Enter Student Email: ");

            String email = scanner.nextLine();

            Student student =
                    studentService.searchByEmail(email);

            System.out.println(student);

        } catch (Exception ex) {

            System.out.println(ex.getMessage());
        }
    }

    public void viewAllStudents() {

        try {

            List<Student> students =
                    studentService.studentDetails();

            System.out.println();
            System.out.println("========== STUDENT LIST ==========");

            students.forEach(System.out::println);

            System.out.println("==================================");

        } catch (Exception ex) {

            System.out.println(ex.getMessage());
        }
    }




    private String getValidEmail() {

        while (true) {

            System.out.print("Student Email: ");

            String email = scanner.nextLine();

            if (Validator.isValidEmail(email)) {
                return email;
            }

            System.out.println(
                    "Invalid email format. Please try again."
            );
        }
    }


    private String getValidPhone() {

        while (true) {

            System.out.print("Student Phone: ");

            String phone = scanner.nextLine();

            if (Validator.isValidPhone(phone)) {
                return phone;
            }

            System.out.println(
                    "Invalid phone number. Enter a valid 10-digit mobile number."
            );
        }
    }

}
