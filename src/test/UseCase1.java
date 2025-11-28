package test;

public class UseCase1 {
		
	    public static void main(String[] args) {
	        String regex = ".*@.*";

	        System.out.println("abc@example".matches(regex)); // true
	        System.out.println("abc".matches(regex));         // false
	        System.out.println("test@123.com".matches(regex)); // true
	    }
	}


