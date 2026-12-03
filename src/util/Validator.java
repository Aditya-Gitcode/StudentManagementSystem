package util;

import java.time.LocalDate;

/** Small helper methods for checking form input. */
public class Validator {

    public static boolean isEmpty(String text) {
        return text == null || text.trim().isEmpty();
    }

    public static boolean isValidEmail(String email) {
        return email != null && email.matches("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");
    }

    public static boolean isValidPhone(String phone) {
        return phone != null && phone.matches("\\d{10}");
    }

    public static boolean isValidDate(String date) {
        try {
            LocalDate.parse(date); // expects yyyy-MM-dd
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}
