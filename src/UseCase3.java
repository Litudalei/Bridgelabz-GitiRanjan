
public class UseCase3 {
	public static boolean isValidLastName(String lastName) {
	    return lastName.matches("[A-Z][a-zA-Z]{2,}");
	}

	public static void main(String[] args) {
		  System.out.println(isValidLastName("Kumar"));  
		    System.out.println(isValidLastName("kumar")); 
		    System.out.println(isValidLastName("Ku"));     
		    System.out.println(isValidLastName("K@mar"));

	}

}
