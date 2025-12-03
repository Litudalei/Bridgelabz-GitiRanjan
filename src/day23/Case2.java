package day23;
import java.util.regex.*;

public class Case2{

    private static final String LAST_NAME_REGEX = "^[A-Z][a-zA-Z]{2,}$";

    public static boolean isValidLastName(String lastName) {
        return lastName != null && lastName.matches(LAST_NAME_REGEX);
    }

    public static void main(String[] args) {

        String[] samples = {"Kumar", "kuMar", "Ku", "Dalei", "A1bc"};

        for (String name : samples) {
            System.out.println(name + " → " + isValidLastName(name));
        }
    }
}

