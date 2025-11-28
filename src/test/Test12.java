package test;

public class Test12 {
	
	    public static void main(String[] args) {
	        String regex = "^(?!.*\\.\\.)([A-Za-z0-9][A-Za-z0-9._%+-]*[A-Za-z0-9%+-])@[A-Za-z0-9-]+(\\.[A-Za-z0-9-]+)*\\.[A-Za-z]{2,}$";

	        System.out.println("abc@gmail.com.1a".matches(regex));  // false
	        System.out.println("abc@gmail.com.in".matches(regex));  // true
	        System.out.println("abc@gmail.com.co".matches(regex));  // true
	        System.out.println("abc@gmail.com.12".matches(regex));  // false
	    }
	}


