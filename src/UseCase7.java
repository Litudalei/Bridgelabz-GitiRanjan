
public class UseCase7 {
	public static boolean hasNumber(String password) {
	    return password.matches(".*[0-9].*");
	}
	public static void main(String[] args) {
	    System.out.println(hasNumber("Abcd1234")); // true
	    System.out.println(hasNumber("Abcdefgh")); // false
	}

}
