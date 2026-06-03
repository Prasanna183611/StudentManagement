package Repository.ImplRepo;

import Entity.Enrollment;
import Repository.EnrollmentRepository;

import java.util.*;

public class ImplEnrollmentRepository implements EnrollmentRepository {

    private static final Map<Long, Enrollment> enrollments = new HashMap<>();

    @Override
    public Enrollment save(Enrollment enrollment) {
        if (enrollment.getEnrollmentId() == null) {
            throw new IllegalArgumentException("Enrollment Id cannot be null");
        }

        enrollments.put(enrollment.getEnrollmentId(), enrollment);
        return enrollment;
    }

    @Override
    public Optional<Enrollment> findById(Long enrollmentId) {
        return Optional.ofNullable(enrollments.get(enrollmentId));
    }

    @Override
    public List<Enrollment> findAll() {
        return new ArrayList<>(enrollments.values());
    }

    @Override
    public Optional<Enrollment> findByStudentId(Long studentId) {
        return enrollments.values()
                .stream()
                .filter(e -> e.getStudentId().equals(studentId))
                .findFirst();
    }

    @Override
    public boolean deleteById(Long enrollmentId) {
        return enrollments.remove(enrollmentId) != null;
    }
}