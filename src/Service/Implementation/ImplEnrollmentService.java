package Service.Implementation;

import Entity.Course;
import Entity.Enrollment;
import Enum.Status;
import Exception.*;
import Repository.CourseRepository;
import Repository.EnrollmentRepository;
import Repository.ImplRepo.ImplCourseRepository;
import Repository.ImplRepo.ImplEnrollmentRepository;
import Service.EnrollmentService;
import Util.IdGenerator;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class ImplEnrollmentService implements EnrollmentService {

    private final EnrollmentRepository enrollmentRepository;
    private final CourseRepository courseRepository;

    public ImplEnrollmentService(

    ) {
        this.enrollmentRepository = new ImplEnrollmentRepository();
        this.courseRepository = new ImplCourseRepository();
    }


    @Override
    public Enrollment registerCourse(
            Long studentId,
            Long courseId) {

        if (studentId == null || courseId == null) {

            throw new EnrollmentValidation(
                    "Student Id and Course Id cannot be null"
            );
        }

        // Validate Course Exists
        Course course =
                courseRepository.findById(courseId)
                        .orElseThrow(() ->
                                new CourseNotFound(
                                        "Course not found : " + courseId
                                ));

        // Capacity Check
        long enrolledCount =
                enrollmentRepository.findAll()
                        .stream()
                        .flatMap(enrollment ->
                                enrollment.getCourseIds().stream())
                        .filter(id ->
                                id.equals(courseId))
                        .count();

        if (enrolledCount >= course.getCourseCapacity()) {

            throw new CourseCapacityExceeding(
                    "Course is full : " + courseId
            );
        }

        Enrollment existingEnrollment =
                enrollmentRepository.findByStudentId(studentId)
                        .orElse(null);

        // First Enrollment
        if (existingEnrollment == null) {

            List<Long> courseIds =
                    new ArrayList<>();

            courseIds.add(courseId);

            Enrollment enrollment =
                    new Enrollment(
                            studentId,
                            courseIds,
                            LocalDateTime.now(),
                            Status.ACTIVE
                    );

            enrollment.setEnrollmentId(
                    IdGenerator.generateEnrollmentId()
            );

            return enrollmentRepository.save(
                    enrollment
            );
        }

        // Duplicate Check
        if (existingEnrollment.getCourseIds()
                .contains(courseId)) {

            throw new DuplicateEnrollment(
                    "Student already enrolled in course : "
                            + courseId
            );
        }

        // Add New Course
        existingEnrollment.getCourseIds()
                .add(courseId);

        existingEnrollment.setEnrollmentDate(
                LocalDateTime.now()
        );

        existingEnrollment.setEnrollmentStatus(
                Status.ACTIVE
        );

        return enrollmentRepository.save(
                existingEnrollment
        );
    }

    @Override
    public Enrollment dropCourse(Long studentId, Long courseId) {

        Enrollment enrollment =
                enrollmentRepository.findByStudentId(studentId)
                        .orElseThrow(() ->
                                new EnrollmentNotFound("Enrollment not found for student: " + studentId));

        if (!enrollment.getCourseIds().contains(courseId)) {
            throw new EnrollmentValidation("Student not enrolled in course: " + courseId);
        }

        enrollment.getCourseIds().remove(courseId);

        if (enrollment.getCourseIds().isEmpty()) {
            enrollment.setEnrollmentStatus(Status.INACTIVE);
        }

        enrollment.setEnrollmentDate(LocalDateTime.now());

        return enrollmentRepository.save(enrollment);
    }

    @Override
    public Enrollment getEnrollmentByStudentId(Long studentId) {

        return enrollmentRepository.findByStudentId(studentId)
                .orElseThrow(() ->
                        new EnrollmentNotFound("No enrollment found for student: " + studentId));
    }

    @Override
    public List<Enrollment> getAllEnrollments() {

        List<Enrollment> list = enrollmentRepository.findAll();

        if (list.isEmpty()) {
            throw new EnrollmentNotFound("No enrollments available");
        }

        return list;
    }
}