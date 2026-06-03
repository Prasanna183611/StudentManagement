package Service;

import Entity.Course;

import java.util.List;

public interface CourseService {

    Course addCourse(Course course);

    Course searchById(Long courseId);

    Course searchByCode(String courseCode);

    List<Course> courseDetails();
}