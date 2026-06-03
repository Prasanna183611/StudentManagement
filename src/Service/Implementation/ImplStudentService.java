package Service.Implementation;

import Entity.Student;
import Exception.StudentAlreadyExists;
import Exception.StudentNotFound;
import Exception.ValidationException;
import Repository.StudentRepository;
import Repository.ImplRepo.ImplStudentRepository;
import Service.StudentService;

import java.util.List;
import java.util.Objects;

public class ImplStudentService implements StudentService {

    private final StudentRepository studentRepository;

    public ImplStudentService() {
        this.studentRepository = new ImplStudentRepository();
    }

    @Override
    public Student addStudent(Student student) {

        validateStudent(student);

        studentRepository.findByEmail(student.getStudentEmail())
                .ifPresent(existing -> {
                    throw new StudentAlreadyExists(
                            student.getStudentEmail()
                    );
                });

        return studentRepository.save(student);
    }

    @Override
    public Student searchById(Long id) {

        return studentRepository.findById(id)
                .orElseThrow(() ->
                        new StudentNotFound(String.valueOf(id)));
    }

    @Override
    public Student searchByName(String name) {

        return studentRepository.findByName(name)
                .orElseThrow(() ->
                        new StudentNotFound(
                                "Student not found with name : " + name
                        ));
    }

    @Override
    public Student searchByEmail(String email) {

        return studentRepository.findByEmail(email)
                .orElseThrow(() ->
                        new StudentNotFound(
                                "Student not found with email : " + email
                        ));
    }

    @Override
    public List<Student> studentDetails() {

        List<Student> students = studentRepository.findAll();

        if (students.isEmpty()) {
            throw new StudentNotFound(
                    "No students found in the system"
            );
        }

        return students;
    }

    private void validateStudent(Student student) {

        Objects.requireNonNull(student,
                "Student object cannot be null");

        if (student.getStudentName() == null ||
                student.getStudentName().isBlank()) {

            throw new ValidationException(
                    "Student name cannot be empty"
            );
        }

        if (student.getStudentEmail() == null ||
                student.getStudentEmail().isBlank()) {

            throw new ValidationException(
                    "Student email cannot be empty"
            );
        }
    }
}