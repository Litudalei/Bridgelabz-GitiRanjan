package test;

public class Test10 {
	
	    public static void main(String[] args) {
	        String regex = "^(?!.*\\.\\.)([A-Za-z0-9][A-Za-z0-9._%+-]*[A-Za-z0-9%+-])@[A-Za-z0-9-]+(\\.[A-Za-z0-9-]+)*\\.[A-Za-z0-9]{2,}$";

	        System.out.println("abc.@gmail.com".matches(regex));  // false
	        System.out.println("abc@gmail.com".matches(regex));   // true
	        System.out.println("abc.2002@gmail.com".matches(regex)); // true
	        System.out.println("abc2002.@gmail.com".matches(regex)); // false
	    }
	}

