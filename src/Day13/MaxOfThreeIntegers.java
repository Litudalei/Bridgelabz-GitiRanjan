package Day13;

public class MaxOfThreeIntegers {

    // UC1: Method to find maximum using compareTo()
    public static Integer max(Integer a, Integer b, Integer c) {

        Integer max = a;      // assume first is max

        if (b.compareTo(max) > 0) {
            max = b;
        }

        if (c.compareTo(max) > 0) {
            max = c;
        }

        return max;
    }

    public static void main(String[] args) {

        // Test Case 1: Max at 1st Position
        System.out.println("Max (1st position): " + max(30, 20, 10));

        // Test Case 2: Max at 2nd Position
        System.out.println("Max (2nd position): " + max(10, 50, 20));

        // Test Case 3: Max at 3rd Position
        System.out.println("Max (3rd position): " + max(10, 20, 90));
    }
}
