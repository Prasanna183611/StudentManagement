package Service;

import Entity.Enrollment;

import java.util.List;

public interface EnrollmentService {

    Enrollment registerCourse(Long studentId, Long courseId);

    Enrollment dropCourse(Long studentId, Long courseId);

    Enrollment getEnrollmentByStudentId(Long studentId);

    List<Enrollment> getAllEnrollments();
}