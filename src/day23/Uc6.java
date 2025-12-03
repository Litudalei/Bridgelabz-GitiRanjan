package day23;

public class Uc6 {

    private static final String PASSWORD_RULE2 = "^(?=.*[A-Z]).+$";

    public static boolean isValidPasswordRule2(String password) {
        return password != null && password.matches(PASSWORD_RULE2);
    }

    public static void main(String[] args) {

        String[] samples = {
                "Password",
                "passWord123",
                "password",
                "PASS123",
                "test@123"
        };

        for (String p : samples) {
            System.out.println(p + " → " + isValidPasswordRule2(p));
        }
    }
}
