package test;

public class Test5 {
	
	    public static void main(String[] args) {
	        String regex = "^[A-Za-z0-9._%+-]+@[A-Za-z0-9-]+(\\.[A-Za-z0-9-]+)*\\.[A-Za-z]{2,}$";

	        System.out.println("abc123@.com.com".matches(regex)); // false
	        System.out.println("abc123@gmail.com".matches(regex)); // true
	    }
	}


