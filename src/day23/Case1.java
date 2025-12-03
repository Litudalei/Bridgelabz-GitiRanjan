package day23;

import java.util.regex.*;

public class Case1 {

    private static final String FIRST_NAME_REGEX = "^[A-Z][a-zA-Z]{2,}$";

    public static boolean isValidFirstName(String firstName) {
        return firstName != null && firstName.matches(FIRST_NAME_REGEX);
    }

    public static void main(String[] args) {

        String[] samples = {"Ram", "raM", "Ra", "Ramesh", "A1bc"};

        for (String name : samples) {
            System.out.println(name + " → " + isValidFirstName(name));
        }
    }
}
