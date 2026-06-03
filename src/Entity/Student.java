package Entity;
import Enum.Department;
import Enum.Status;

public class Student {
//    studentId
    // studentName
//    studentEmail
//    studentPhone
//    department
//    academicYear
//    studentStatus

    private Long studentId;
    private String studentName;
    private String studentEmail;
    private String studentPhone;
    private Department department;
    private String academicYear;
    private Status status;

    public Student( String studentName, String studentEmail, String studentPhone,
                   String academicYear, Department department, Status status) {
        this.studentName = studentName;
        this.studentEmail = studentEmail;
        this.studentPhone = studentPhone;
        this.academicYear = academicYear;
        this.department = department;
        this.status = status;
    }


    public Long getStudentId() {
        return studentId;
    }

    public void setStudentId(Long studentId) {
        this.studentId = studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public String getStudentEmail() {
        return studentEmail;
    }

    public void setStudentEmail(String studentEmail) {
        this.studentEmail = studentEmail;
    }

    public String getStudentPhone() {
        return studentPhone;
    }

    public void setStudentPhone(String studentPhone) {
        this.studentPhone = studentPhone;
    }

    public String getAcademicYear() {
        return academicYear;
    }

    public void setAcademicYear(String academicYear) {
        this.academicYear = academicYear;
    }

    public Department getDepartment() {
        return department;
    }

    public void setDepartment(Department department) {
        this.department = department;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Student{" +
                "studentId=" + studentId +
                ", studentName='" + studentName + '\'' +
                ", studentEmail='" + studentEmail + '\'' +
                ", studentPhone='" + studentPhone + '\'' +
                ", department=" + department +
                ", academicYear='" + academicYear + '\'' +
                ", status=" + status +
                '}';
    }
}
