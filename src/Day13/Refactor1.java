package Day13;

public class Refactor1 {

    
    public static <T extends Comparable<T>> T max(T a, T b, T c) {

        T max = a;

        if (b.compareTo(max) > 0) {
            max = b;
        }

        if (c.compareTo(max) > 0) {
            max = c;
        }

        return max;
    }

    public static void main(String[] args) {

        
        System.out.println("Integer Max: " + max(30, 20, 10));   // Max at 1st
        System.out.println("Integer Max: " + max(10, 50, 20));   // Max at 2nd
        System.out.println("Integer Max: " + max(10, 20, 90));   // Max at 3rd

        
        System.out.println("Float Max: " + max(4.5f, 2.3f, 1.8f));  
        System.out.println("Float Max: " + max(3.2f, 9.8f, 4.4f));  
        System.out.println("Float Max: " + max(1.1f, 2.2f, 7.7f));  

        
        System.out.println("String Max: " + max("Apple", "Peach", "Banana"));
        System.out.println("String Max: " + max("Peach", "Apple", "Banana"));   // Max at 1st
        System.out.println("String Max: " + max("Banana", "Peach", "Apple"));   // Max at 2nd
        System.out.println("String Max: " + max("Apple", "Banana", "Peach"));   // Max at 3rd
    }
}

