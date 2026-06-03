package Exception;

public class DuplicateEnrollment extends RuntimeException {
    public DuplicateEnrollment(String message) {
        super(message);
    }
}
