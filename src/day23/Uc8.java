package day23;
public class Uc8 {

    // Exactly 1 special character from the given set
    private static final String PASSWORD_RULE4 =
            "^(?=[^@#$%^&*!+._-]*[@#$%^&*!+._-][^@#$%^&*!+._-]*$).+$";

    public static boolean isValidPasswordRule4(String password) {
        return password != null && password.matches(PASSWORD_RULE4);
    }

    public static void main(String[] args) {

        String[] samples = {
                "Pass@123",     // 1 special → true
                "Pass@@123",    // 2 special → false
                "Pass123",      // 0 special → false
                "Te$ting",       // 1 special → true
                "A1#bcD@e"      // 2 special → false
        };

        for (String p : samples) {
            System.out.println(p + " → " + isValidPasswordRule4(p));
        }
    }
}

