package test;

public class Test13 {
	
	    public static void main(String[] args) {
	        String regex =
	                "^(?!.*\\.\\.)([A-Za-z0-9][A-Za-z0-9._%+-]*[A-Za-z0-9%+-])@" +
	                "[A-Za-z0-9-]+(\\.[A-Za-z0-9-]*[0-9-][A-Za-z0-9-]*)*" +
	                "\\.[A-Za-z]{2,}$";

	        System.out.println("abc@gmail.com.aa.au".matches(regex)); // false
	        System.out.println("abc@gmail.co.in".matches(regex));     // true
	        System.out.println("abc@gmail.com".matches(regex));       // true
	        System.out.println("abc@gmail.xyz.abc".matches(regex));   // false
	    }
	}


