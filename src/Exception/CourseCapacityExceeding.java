package Exception;

public class CourseCapacityExceeding extends RuntimeException {
    public CourseCapacityExceeding(String message) {
        super(message);
    }
}
