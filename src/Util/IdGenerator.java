package Util;

public class IdGenerator {
    private static long studentId = 1000L;
    private static long courseId = 1000L;
    private static long facultyId = 1000L;
    private static long enrollmentId = 1000L;

    public static long generateStudentId() {
        return ++studentId;
    }

    public static long generateCourseId() {
        return ++courseId;
    }

    public static long generateFacultyId() {
        return ++facultyId;
    }

    public static long generateEnrollmentId() {
        return ++enrollmentId;
    }
}
