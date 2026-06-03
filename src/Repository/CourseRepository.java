package Repository;

import Entity.Course;

import java.util.List;
import java.util.Optional;

public interface CourseRepository {

    Course save(Course course);

    Optional<Course> findById(Long courseId);

    Optional<Course> findByCode(String courseCode);

    List<Course> findAll();

    boolean deleteById(Long courseId);

    boolean existsById(Long courseId);
}
