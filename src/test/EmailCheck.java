package test;



public class EmailCheck {
    public static void main(String[] args) {
        String regex = "^[A-Za-z0-9._%+-]+@[A-Za-z0-9-]+(\\.[A-Za-z0-9-]+)*\\.[A-Za-z]{2,}$";

        System.out.println("abc@.com.my".matches(regex)); // false
        System.out.println("abc@domain.com".matches(regex)); // true
        System.out.println("abc@xyz.co.in".matches(regex)); // true
    }
}

