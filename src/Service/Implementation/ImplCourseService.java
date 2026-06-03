package Service.Implementation;

import Entity.Course;
import Exception.CourseAlreadyExists;
import Exception.CourseNotFound;
import Exception.ValidationException;
import Repository.CourseRepository;
import Repository.ImplRepo.ImplCourseRepository;
import Service.CourseService;
import Util.IdGenerator;

import java.util.List;
import java.util.Objects;

public class ImplCourseService
        implements CourseService {

    private final CourseRepository courseRepository;

    public ImplCourseService() {

        this.courseRepository =
                new ImplCourseRepository();
    }

    @Override
    public Course addCourse(Course course) {

        validateCourse(course);

        courseRepository.findByCode(
                course.getCourseCode()
        ).ifPresent(existing -> {

            throw new CourseAlreadyExists(
                    course.getCourseCode()
            );
        });

        course.setCourseId(
                IdGenerator.generateCourseId()
        );

        return courseRepository.save(course);
    }

    @Override
    public Course searchById(Long courseId) {

        return courseRepository.findById(courseId)
                .orElseThrow(() ->
                        new CourseNotFound(
                                String.valueOf(courseId)
                        ));
    }

    @Override
    public Course searchByCode(String courseCode) {

        return courseRepository.findByCode(courseCode)
                .orElseThrow(() ->
                        new CourseNotFound(
                                "Course not found with code : "
                                        + courseCode
                        ));
    }

    @Override
    public List<Course> courseDetails() {

        List<Course> courses =
                courseRepository.findAll();

        if (courses.isEmpty()) {

            throw new CourseNotFound(
                    "No courses available"
            );
        }

        return courses;
    }

    private void validateCourse(
            Course course) {

        Objects.requireNonNull(
                course,
                "Course cannot be null"
        );

        if (course.getCourseCode() == null
                || course.getCourseCode().isBlank()) {

            throw new ValidationException(
                    "Course code cannot be empty"
            );
        }

        if (course.getCourseDepartment()
                == null) {

            throw new ValidationException(
                    "Department cannot be empty"
            );
        }

        if (course.getCourseCredits()
                <= 0) {

            throw new ValidationException(
                    "Credits must be greater than 0"
            );
        }

        if (course.getCourseCredits()
                > 6) {

            throw new ValidationException(
                    "Credits cannot exceed 6"
            );
        }

        if (course.getCourseCapacity()
                <= 0) {

            throw new ValidationException(
                    "Course capacity must be greater than 0"
            );
        }

        if (course.getFacultyId()
                == null) {

            throw new ValidationException(
                    "Faculty Id cannot be null"
            );
        }
    }
}