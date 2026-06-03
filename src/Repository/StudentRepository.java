package Repository;

import Entity.Student;

import java.util.List;
import java.util.Optional;

public interface StudentRepository {
    Student save(Student student);

    Optional<Student> findById(Long studentId);

    Optional<Student> findByEmail(String email);

    Optional<Student> findByName(String name);

    List<Student> findAll();

    boolean deleteById(Long studentId);

    boolean existsById(Long studentId);
}
