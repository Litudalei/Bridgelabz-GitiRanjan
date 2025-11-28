
public class UseCase4 {
	public static boolean isValidMobile(String mobile) {
	    return mobile.matches("^[0-9]{2}\\s[6-9][0-9]{9}$");
	}

	public static void main(String[] args) {
		 System.out.println(isValidMobile("91 9919819801")); // true
		    System.out.println(isValidMobile("91 9876543210")); // true
		    System.out.println(isValidMobile("91 1234567890")); // false
		    System.out.println(isValidMobile("919876543210"));  // false

	}

}
