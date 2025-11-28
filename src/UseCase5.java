
public class UseCase5 {
	public static boolean isValidPasswordRule1(String password) {
	    return password.matches("^.{8,}$");
	}


	public static void main(String[] args) {
	    System.out.println(isValidPasswordRule1("abcdefgh")); // true
	    System.out.println(isValidPasswordRule1("abc123"));   // false
	}

}
