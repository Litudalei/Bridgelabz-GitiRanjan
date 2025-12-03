package day23;

public class Uc5 {
	 

	    private static final String PASSWORD_RULE1 = "^.{8,}$";

	    public static boolean isValidPassword(String password) {
	        return password != null && password.matches(PASSWORD_RULE1);
	    }

	    public static void main(String[] args) {

	        String[] samples = {
	                "abcd1234",
	                "12345678",
	                "abc", 
	                "Pass@123",
	                "A1@bc"
	        };

	        for (String p : samples) {
	            System.out.println(p + " → " + isValidPassword(p));
	        }
	    }
	}


