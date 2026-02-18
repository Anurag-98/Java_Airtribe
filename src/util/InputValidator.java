package util;

public class InputValidator {

    // Parse int safely
    public static int readInt(String input) {
        try {
            return Integer.parseInt(input.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Please enter a valid number.");
        }
    }

    // Simple email validation
    public static boolean isValidEmail(String email) {
        return email != null && email.contains("@");
    }

    // Check empty strings
    public static void validateNotEmpty(String value, String fieldName) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(fieldName + " cannot be empty.");
        }
    }
}
