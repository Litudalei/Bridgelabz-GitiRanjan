package Day13;

public class FloatsThree {

    // Method to find maximum using compareTo()
    public static Float max(Float a, Float b, Float c) {

        Float max = a;   // assume first is max

        if (b.compareTo(max) > 0) {
            max = b;
        }

        if (c.compareTo(max) > 0) {
            max = c;
        }

        return max;
    }

    public static void main(String[] args) {

        // Test Case 1
        System.out.println("Max of (4.5, 2.3, 1.8): " + max(4.5f, 2.3f, 1.8f));

        // Test Case 2
        System.out.println("Max of (3.2, 9.8, 4.4): " + max(3.2f, 9.8f, 4.4f));

        // Test Case 3
        System.out.println("Max of (1.1, 2.2, 7.7): " + max(1.1f, 2.2f, 7.7f));
    }
}

