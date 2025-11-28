package test;

public class Test6 {
	
	    public static void main(String[] args) {
	        String regex = "^[A-Za-z0-9][A-Za-z0-9._%+-]*@[A-Za-z0-9-]+(\\.[A-Za-z0-9-]+)*\\.[A-Za-z]{2,}$";

	        System.out.println(".abc@abc.com".matches(regex));  // false
	        System.out.println("abc@abc.com".matches(regex));   // true
	        System.out.println("a.bc@abc.com".matches(regex));  // true
	    }
	}


