package Entity;

import Enum.Department;

public class Course {
//    courseId
//    courseCode
//    courseDepartment
//    courseCredits
//    courseCapacity
//    facultyDetails

    private Long courseId;
    private String courseCode;
    private String courseName;
    private Department courseDepartment;
    private int courseCredits;
    private int courseCapacity;
    private Long facultyId; //fk -> faculty id

    public Course(String courseCode, String courseName, Department courseDepartment, int courseCredits,
                  Long facultyId, int courseCapacity) {
        this.courseCode = courseCode;
        this.courseName = courseName;
        this.courseDepartment = courseDepartment;
        this.courseCredits = courseCredits;
        this.facultyId = facultyId;
        this.courseCapacity = courseCapacity;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public Long getCourseId() {
        return courseId;
    }

    public void setCourseId(Long courseId) {
        this.courseId = courseId;
    }

    public String getCourseCode() {
        return courseCode;
    }

    public void setCourseCode(String courseCode) {
        this.courseCode = courseCode;
    }

    public Department getCourseDepartment() {
        return courseDepartment;
    }

    public void setCourseDepartment(Department courseDepartment) {
        this.courseDepartment = courseDepartment;
    }

    public int getCourseCapacity() {
        return courseCapacity;
    }

    public void setCourseCapacity(int courseCapacity) {
        this.courseCapacity = courseCapacity;
    }

    public int getCourseCredits() {
        return courseCredits;
    }

    public void setCourseCredits(int courseCredits) {
        this.courseCredits = courseCredits;
    }

    public Long getFacultyId() {
        return facultyId;
    }

    public void setFacultyId(Long facultyId) {
        this.facultyId = facultyId;
    }

    @Override
    public String toString() {
        return "Course{" +
                "courseId=" + courseId +
                ", courseCode='" + courseCode + '\'' +
                ", courseName='" + courseName + '\'' +
                ", courseDepartment=" + courseDepartment +
                ", courseCredits=" + courseCredits +
                ", courseCapacity=" + courseCapacity +
                ", facultyId=" + facultyId +
                '}';
    }
}
