package test;

public class Test11 {
	
	    public static void main(String[] args) {
	        String regex = "^(?!.*\\.\\.)([A-Za-z0-9][A-Za-z0-9._%+-]*[A-Za-z0-9%+-])@[A-Za-z0-9-]+(\\.[A-Za-z0-9-]+)*\\.[A-Za-z0-9]{2,}$";

	        System.out.println("abc@abc@gmail.com".matches(regex)); // false
	        System.out.println("abc@gmail.com".matches(regex));     // true
	        System.out.println("name.surname@domain.in".matches(regex)); // true
	    }
	}


