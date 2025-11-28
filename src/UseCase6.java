
public class UseCase6 {
	public static boolean hasUpperCase(String password) {
	    return password.matches(".*[A-Z].*");
	}
	public static void main(String[] args) {
	    System.out.println(hasUpperCase("Abcdef12")); // true
	    System.out.println(hasUpperCase("abcdef12")); // false
	}

}
