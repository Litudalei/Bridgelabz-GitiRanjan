package Day13;


public class ThreeStrings {

   
    public static String max(String a, String b, String c) {

        String max = a;   // assume first is max

        if (b.compareTo(max) > 0) {
            max = b;
        }

        if (c.compareTo(max) > 0) {
            max = c;
        }

        return max;
    }

    public static void main(String[] args) {

        // UC3 Test Case Example: Apple, Peach, Banana
        System.out.println("Max of (Apple, Peach, Banana): " + max("Apple", "Peach", "Banana"));

        
        
        System.out.println("Max: " + max("Peach", "Apple", "Banana"));

        
        System.out.println("Max: " + max("Banana", "Peach", "Apple"));

        
        System.out.println("Max: " + max("Apple", "Banana", "Peach"));
    }
}
