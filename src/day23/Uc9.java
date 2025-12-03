package day23;

public class Uc9 {

    private static final String EMAIL_REGEX =
            "^[a-zA-Z0-9]+([._+-]?[a-zA-Z0-9]+)*@[a-zA-Z0-9]+(\\.[a-zA-Z]{2,})+$";

    public static boolean isValidEmail(String email) {
        return email != null && email.matches(EMAIL_REGEX);
    }

    public static void main(String[] args) {

        String[] samples = {
                // Valid samples
                "abc@yahoo.com",
                "abc-100@yahoo.com",
                "abc.100@yahoo.com",
                "abc111@abc.com",
                "abc-100@abc.net",
                "abc.100@abc.com.au",
                "abc@1.com",
                "abc@gmail.com.com",
                "abc+100@gmail.com",

                // Invalid samples
                ".abc@abc.com",
                "abc@abc@gmail.com",
                "abc..2002@gmail.com",
                "abc.@gmail.com",
                "abc123@.com",
                "abc123@.com.com",
                "abc123@gmail.a",
                "abc@%*.com",
                "abc.@gmail.com",
                "abc@gmail.com.1a",
                "abc@gmail.com.aa.au"
        };

        for (String email : samples) {
            System.out.println(email + " => " + isValidEmail(email));
        }
    }
}

