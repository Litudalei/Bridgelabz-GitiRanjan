package test;

public class Test7 {
	
	    public static void main(String[] args) {
	        String regex = "^[A-Za-z0-9][A-Za-z0-9._%+-]*@[A-Za-z0-9-]+(\\.[A-Za-z0-9-]+)*\\.[A-Za-z]{2,}$";

	        System.out.println("abc()*@gmail.com".matches(regex));  // false
	        System.out.println("abc-123@gmail.com".matches(regex)); // true
	        System.out.println("abc_123@gmail.com".matches(regex)); // true
	        System.out.println("ab.c+1@gmail.com".matches(regex));  // true
	    }
	}


