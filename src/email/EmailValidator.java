package email;

import java.util.regex.Pattern;

public class EmailValidator {
    private static final String Email_Regex = "^[a-zA-Z0-9_+&*-]+(?:\\.[a-zA-Z0-9_+&*-]+)*@(?:[a-zA-Z0-9-]+\\.)+[a-zA-Z]{2,7}$";

    private static final Pattern PATTERN = Pattern.compile(Email_Regex);

    public static boolean isValidEmail(String email) {
        if (email == null || email.trim().isEmpty())
            return false;

    return PATTERN.matcher(email).matches();
}
}