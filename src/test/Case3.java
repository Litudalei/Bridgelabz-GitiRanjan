package test;

public class Case3 {
	
	    public static void main(String[] args) {
	        String regex = "^[A-Za-z0-9._%+-]+@[A-Za-z0-9-]+(\\.[A-Za-z0-9-]+)*\\.[A-Za-z]{2,}$";

	        System.out.println("abc123@gmail.a".matches(regex));     // false
	        System.out.println("abc123@gmail.ab".matches(regex));    // true
	        System.out.println("abc123@gmail.com".matches(regex));   // true
	    }
	}


