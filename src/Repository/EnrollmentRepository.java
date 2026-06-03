package Repository;

import Entity.Enrollment;

import java.util.List;
import java.util.Optional;

public interface EnrollmentRepository {

    Enrollment save(Enrollment enrollment);

    Optional<Enrollment> findById(Long enrollmentId);

    List<Enrollment> findAll();

    Optional<Enrollment> findByStudentId(Long studentId);

    boolean deleteById(Long enrollmentId);
}