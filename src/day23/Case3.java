package day23;

import java.util.regex.*;

public class Case3
{

    private static final String EMAIL_REGEX =
            "^[a-zA-Z0-9]+([._+-][a-zA-Z0-9]+)?@[a-zA-Z0-9]+(\\.[a-zA-Z]{2,})(\\.[a-zA-Z]{2,})?$";

    public static boolean isValidEmail(String email) {
        return email != null && email.matches(EMAIL_REGEX);
    }

    public static void main(String[] args) {

        String[] samples = {
                "abc.xyz@bl.co.in",
                "abc@bl.co",
                "abc-100@abc.net",
                "abc..2002@gmail.com",
                "abc.@gmail.com",
                "abc@abc@gmail.com"
        };

        for (String e : samples) {
            System.out.println(e + " → " + isValidEmail(e));
        }
    }
}
