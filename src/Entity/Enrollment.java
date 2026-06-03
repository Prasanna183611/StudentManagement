package Entity;

import java.time.LocalDateTime;
import java.util.List;

import Enum.Status;

public class Enrollment {
//    enrolmentId
//    studentDetails
//    courseDetails
//    enrollmentDate
//    enrollmentStatus

    private Long enrollmentId;
    private Long studentId;
    private List<Long> courseIds;
    private LocalDateTime enrollmentDate;
    private Status enrollmentStatus;

    public Enrollment(Long studentId, List<Long> courseIds,
                      LocalDateTime enrollmentDate,
                      Status enrollmentStatus) {

        this.studentId = studentId;
        this.courseIds = courseIds;
        this.enrollmentDate = enrollmentDate;
        this.enrollmentStatus = enrollmentStatus;
    }

    public Long getEnrollmentId() {
        return enrollmentId;
    }

    public void setEnrollmentId(Long enrollmentId) {
        this.enrollmentId = enrollmentId;
    }

    public Long getStudentId() {
        return studentId;
    }

    public void setStudentId(Long studentId) {
        this.studentId = studentId;
    }


    public List<Long> getCourseIds() {
        return courseIds;
    }

    public void setCourseIds(List<Long> courseIds) {
        this.courseIds = courseIds;
    }

    public LocalDateTime getEnrollmentDate() {
        return enrollmentDate;
    }

    public void setEnrollmentDate(LocalDateTime enrollmentDate) {
        this.enrollmentDate = enrollmentDate;
    }

    public Status getEnrollmentStatus() {
        return enrollmentStatus;
    }

    public void setEnrollmentStatus(Status enrollmentStatus) {
        this.enrollmentStatus = enrollmentStatus;
    }

    @Override
    public String toString() {
        return "Enrollment{" +
                "enrollmentId=" + enrollmentId +
                ", studentId=" + studentId +
                ", courseIds=" + courseIds +
                ", enrollmentDate=" + enrollmentDate +
                ", enrollmentStatus=" + enrollmentStatus +
                '}';
    }
}
