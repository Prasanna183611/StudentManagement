package Controller;

import Entity.Faculty;
import Enum.Department;
import Repository.FacultyRepository;
import Repository.ImplRepo.ImplFacultyRepository;
import Service.FacultyService;
import Service.Implementation.ImplFacultyService;
import Util.EnumSelector;
import Util.Validator;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class FacultyController {

    private static final Scanner scanner =
            new Scanner(System.in);

    private final FacultyService facultyService;

    public FacultyController(FacultyService facultyService) {
        this.facultyService = facultyService;
    }

    public void facultyManagement() {

        while (true) {

            System.out.println("----------FACULTY MANAGEMENT----------");
            System.out.println("1. Add Faculty");
            System.out.println("2. Search Faculty");
            System.out.println("3. View All Faculties");
            System.out.println("4. Back");
            System.out.println("--------------------------------------");

            System.out.print("Choose your option: ");

            try {

                int option = scanner.nextInt();
                scanner.nextLine();

                switch (option) {

                    case 1 -> addFaculty();

                    case 2 -> searchFacultyMenu();

                    case 3 -> viewAllFaculties();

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

    public void addFaculty() {

        try {

            String facultyName =
                    getValidFacultyName();

            String facultyEmail =
                    getValidFacultyEmail();

            Department department =
                    EnumSelector.selectEnum(
                            Department.class,
                            "Select Department"
                    );

            Faculty faculty =
                    new Faculty(
                            facultyName,
                            department,
                            facultyEmail,
                            new ArrayList<>()
                    );

            Faculty savedFaculty =
                    facultyService.addFaculty(
                            faculty
                    );

            System.out.println();
            System.out.println(
                    "Faculty Added Successfully"
            );
            System.out.println(
                    savedFaculty
            );

        } catch (Exception ex) {

            System.out.println(
                    ex.getMessage()
            );
        }
    }

    public void searchFacultyMenu() {

        while (true) {

            System.out.println();
            System.out.println("----------SEARCH FACULTY----------");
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

                    case 1 -> searchFacultyById();

                    case 2 -> searchFacultyByName();

                    case 3 -> searchFacultyByEmail();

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

    public void searchFacultyById() {

        try {

            System.out.print(
                    "Enter Faculty Id: "
            );

            Long facultyId =
                    scanner.nextLong();

            scanner.nextLine();

            Faculty faculty =
                    facultyService.searchById(
                            facultyId
                    );

            System.out.println(
                    faculty
            );

        } catch (Exception ex) {

            System.out.println(
                    ex.getMessage()
            );
        }
    }

    public void searchFacultyByName() {

        try {

            System.out.print(
                    "Enter Faculty Name: "
            );

            String name =
                    scanner.nextLine();

            Faculty faculty =
                    facultyService.searchByName(
                            name
                    );

            System.out.println(
                    faculty
            );

        } catch (Exception ex) {

            System.out.println(
                    ex.getMessage()
            );
        }
    }

    public void searchFacultyByEmail() {

        try {

            System.out.print(
                    "Enter Faculty Email: "
            );

            String email =
                    scanner.nextLine();

            Faculty faculty =
                    facultyService.searchByEmail(
                            email
                    );

            System.out.println(
                    faculty
            );

        } catch (Exception ex) {

            System.out.println(
                    ex.getMessage()
            );
        }
    }

    public void viewAllFaculties() {

        try {

            List<Faculty> faculties =
                    facultyService.facultyDetails();

            System.out.println();
            System.out.println(
                    "========== FACULTY LIST =========="
            );

            faculties.forEach(
                    System.out::println
            );

            System.out.println(
                    "=================================="
            );

        } catch (Exception ex) {

            System.out.println(
                    ex.getMessage()
            );
        }
    }

    private String getValidFacultyName() {

        while (true) {

            System.out.print(
                    "Faculty Name: "
            );

            String name =
                    scanner.nextLine();

            if (!name.isBlank()) {

                return name;
            }

            System.out.println(
                    "Faculty name cannot be empty."
            );
        }
    }

    private String getValidFacultyEmail() {

        while (true) {

            System.out.print(
                    "Faculty Email: "
            );

            String email =
                    scanner.nextLine();

            if (Validator.isValidEmail(
                    email
            )) {

                return email;
            }

            System.out.println(
                    "Invalid email format."
            );
        }
    }
}