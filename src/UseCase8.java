
public class UseCase8 {
	public static boolean hasExactlyOneSpecialChar(String password) {
	    return password.matches("^(?=.*[A-Za-z0-9])(?=[^!@#$%^&*]*[!@#$%^&*][^!@#$%^&*]*$).+$");
	}
	public static void main(String[] args) {
	    System.out.println(hasExactlyOneSpecialChar("Abcd1234@"));  // true
	    System.out.println(hasExactlyOneSpecialChar("Abcd1234"));   // false
	    System.out.println(hasExactlyOneSpecialChar("Abcd@1234#")); // false
	}

}
