package Repository.ImplRepo;

import Entity.Student;
import Repository.StudentRepository;

import java.util.*;

public class ImplStudentRepository implements StudentRepository {

    private static final Map<Long, Student> students = new HashMap<>();

    @Override
    public Student save(Student student) {

        Objects.requireNonNull(student, "Student cannot be null");

        students.put(student.getStudentId(), student);

        return student;
    }

    @Override
    public Optional<Student> findById(Long studentId) {

        if (studentId == null) {
            return Optional.empty();
        }

        return Optional.ofNullable(students.get(studentId));
    }

    @Override
    public Optional<Student> findByEmail(String email) {

        if (email == null || email.isBlank()) {
            return Optional.empty();
        }

        return students.values()
                .stream()
                .filter(student ->
                        email.equalsIgnoreCase(student.getStudentEmail()))
                .findFirst();
    }

    @Override
    public Optional<Student> findByName(String name) {

        if (name == null || name.isBlank()) {
            return Optional.empty();
        }

        return students.values()
                .stream()
                .filter(student ->
                        name.equalsIgnoreCase(student.getStudentName()))
                .findFirst();
    }

    @Override
    public List<Student> findAll() {
        return new ArrayList<>(students.values());
    }

    @Override
    public boolean deleteById(Long studentId) {

        if (studentId == null) {
            return false;
        }

        return students.remove(studentId) != null;
    }

    @Override
    public boolean existsById(Long studentId) {

        if (studentId == null) {
            return false;
        }

        return students.containsKey(studentId);
    }
}