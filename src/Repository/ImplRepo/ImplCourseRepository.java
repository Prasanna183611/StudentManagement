package Repository.ImplRepo;

import Entity.Course;
import Repository.CourseRepository;

import java.util.*;

public class ImplCourseRepository implements CourseRepository {

    private static final Map<Long, Course> courses =
            new HashMap<>();

    @Override
    public Course save(Course course) {

        if (course == null) {
            throw new IllegalArgumentException(
                    "Course cannot be null"
            );
        }

        if (course.getCourseId() == null) {
            throw new IllegalArgumentException(
                    "Course Id cannot be null"
            );
        }

        courses.put(
                course.getCourseId(),
                course
        );

        return course;
    }

    @Override
    public Optional<Course> findById(Long courseId) {

        if (courseId == null) {
            return Optional.empty();
        }

        return Optional.ofNullable(
                courses.get(courseId)
        );
    }

    @Override
    public Optional<Course> findByCode(String courseCode) {

        if (courseCode == null ||
                courseCode.isBlank()) {

            return Optional.empty();
        }

        return courses.values()
                .stream()
                .filter(Objects::nonNull)
                .filter(course ->
                        course.getCourseCode() != null)
                .filter(course ->
                        course.getCourseCode()
                                .equalsIgnoreCase(
                                        courseCode.trim()
                                ))
                .findFirst();
    }

    @Override
    public List<Course> findAll() {

        if (courses.isEmpty()) {
            return Collections.emptyList();
        }

        return new ArrayList<>(
                courses.values()
        );
    }

    @Override
    public boolean deleteById(Long courseId) {

        if (courseId == null) {
            return false;
        }

        return courses.remove(courseId)
                != null;
    }

    @Override
    public boolean existsById(Long courseId) {

        if (courseId == null) {
            return false;
        }

        return courses.containsKey(
                courseId
        );
    }
}