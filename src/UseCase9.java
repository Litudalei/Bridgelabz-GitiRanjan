public class UseCase9 {

    
    private static final String EMAIL_REGEX =
            "^[a-zA-Z0-9]+(\\.[a-zA-Z0-9]+)?@[a-zA-Z0-9]+\\.[a-zA-Z]{2,}(\\.[a-zA-Z]{2,})?$";

    public static boolean isValidEmail(String email) {
        return email.matches(EMAIL_REGEX);
    }

    public static void main(String[] args) {

        
        System.out.println(isValidEmail("abc@bl.co"));           // true
        System.out.println(isValidEmail("abc.xyz@bl.co"));       // true
        System.out.println(isValidEmail("abc@bl.co.in"));        // true
        System.out.println(isValidEmail("abc.xyz@bl.co.in"));    // true

        
        System.out.println(isValidEmail("abc..xyz@bl.co"));      // false
        System.out.println(isValidEmail("abc@bl"));              // false
        System.out.println(isValidEmail("abc@.co.in"));          // false
        System.out.println(isValidEmail("abcxyz@blco.in"));      // false
        System.out.println(isValidEmail("abc.@bl.co"));          // false
    }
}

