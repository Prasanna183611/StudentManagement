package Util;

import java.util.regex.Pattern;

public final class Validator {

    private Validator() {
    }

    private static final Pattern EMAIL_PATTERN =
            Pattern.compile(
                    "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$"
            );

    private static final Pattern PHONE_PATTERN =
            Pattern.compile(
                    "^[6-9]\\d{9}$"
            );

    public static boolean isValidEmail(String email) {

        return email != null
                && EMAIL_PATTERN.matcher(email).matches();
    }

    public static boolean isValidPhone(String phone) {

        return phone != null
                && PHONE_PATTERN.matcher(phone).matches();
    }


    private static final Pattern COURSE_CODE_PATTERN =
            Pattern.compile(
                    "^[A-Z]{2,5}[0-9]{2,4}$"
            );

    public static boolean isValidCourseCode(
            String courseCode) {

        return courseCode != null
                && COURSE_CODE_PATTERN
                .matcher(courseCode)
                .matches();
    }
}