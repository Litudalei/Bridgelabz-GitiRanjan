package day23;
public class Uc4 {

    private static final String MOBILE_REGEX = "^91\\s[0-9]{10}$";

    public static boolean isValidMobile(String mobile) {
        return mobile != null && mobile.matches(MOBILE_REGEX);
    }

    public static void main(String[] args) {

        String[] samples = {
                "91 9919819801",
                "91 1234567890",
                "919919819801",
                "91-9919819801",
                "91 99198"
        };

        for (String m : samples) {
            System.out.println(m + " → " + isValidMobile(m));
        }
    }
}
