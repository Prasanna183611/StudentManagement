package Repository;

import Entity.Faculty;

import java.util.List;
import java.util.Optional;

public interface FacultyRepository {

    Faculty save(Faculty faculty);

    Optional<Faculty> findById(Long facultyId);

    Optional<Faculty> findByEmail(String email);

    Optional<Faculty> findByName(String name);

    List<Faculty> findAll();

    boolean deleteById(Long facultyId);

    boolean existsById(Long facultyId);
}