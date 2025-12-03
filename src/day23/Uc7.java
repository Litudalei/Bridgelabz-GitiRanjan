package day23;

public class Uc7 {

    private static final String PASSWORD_RULE3 = "^(?=.*[0-9]).+$";

    public static boolean isValidPasswordRule3(String password) {
        return password != null && password.matches(PASSWORD_RULE3);
    }

    public static void main(String[] args) {

        String[] samples = {
                "Pass123",
                "password",
                "PASS1@#$",
                "Test@abc",
                "A1@bcD"
        };

        for (String p : samples) {
            System.out.println(p + " → " + isValidPasswordRule3(p));
        }
    }
}

