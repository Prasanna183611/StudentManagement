package Exception;

public class CourseAlreadyExists extends RuntimeException {
    public CourseAlreadyExists(String message) {
        super(message);
    }
}
