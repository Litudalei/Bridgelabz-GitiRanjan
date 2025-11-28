
public class UseCase1 {

	public static boolean isValidFirstName(String firstName) {
	    return firstName.matches("[A-Z][a-zA-Z]{2,}");
	}
	public static void main(String[] args) {
	    System.out.println(isValidFirstName("Ram"));   
	    System.out.println(isValidFirstName("raM"));   
	    System.out.println(isValidFirstName("Ra"));    
	    System.out.println(isValidFirstName("R@m"));   
	}


}
