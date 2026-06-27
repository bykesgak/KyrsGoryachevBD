package util;

public class PasswordValidator {

    private static final String REGEX =
            "^(?=.*[A-Z])(?=.*\\d)(?=.*[@#$%^&+=!]).{8,}$";

    public static boolean isValid(String password) {
        return password.matches(REGEX);
    }

}
