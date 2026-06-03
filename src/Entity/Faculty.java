package Entity;

import Enum.Department;

import java.util.List;

public class Faculty {
//    facultyId
//    facultyName
//    facultyDepartment
//    facultyEmail
//    assignedCourses

    private Long facultyId;
    private String facultyName;
    private Department facultyDepartment;
    private String facultyEmail;
    private List<Long> courseIds;

    public Faculty(String facultyName, Department facultyDepartment, String facultyEmail,
                   List<Long> courseIds) {
        this.facultyName = facultyName;
        this.facultyDepartment = facultyDepartment;
        this.facultyEmail = facultyEmail;
        this.courseIds = courseIds;
    }

    public String getFacultyName() {
        return facultyName;
    }

    public Long getFacultyId() {
        return facultyId;
    }

    public void setFacultyId(Long facultyId) {
        this.facultyId = facultyId;
    }

    public void setFacultyName(String facultyName) {
        this.facultyName = facultyName;
    }

    public Department getFacultyDepartment() {
        return facultyDepartment;
    }

    public void setFacultyDepartment(Department facultyDepartment) {
        this.facultyDepartment = facultyDepartment;
    }

    public String getFacultyEmail() {
        return facultyEmail;
    }

    public void setFacultyEmail(String facultyEmail) {
        this.facultyEmail = facultyEmail;
    }

    public List<Long> getCourseIds() {
        return courseIds;
    }

    public void setCourseIds(List<Long> courseIds) {
        this.courseIds = courseIds;
    }

    @Override
    public String toString() {
        return "Faculty{" +
                "facultyId=" + facultyId +
                ", facultyName='" + facultyName + '\'' +
                ", facultyDepartment=" + facultyDepartment +
                ", facultyEmail='" + facultyEmail + '\'' +
                ", courseIds=" + courseIds +
                '}';
    }
}
