package Day13;
public class Case3 {

    // Method to find maximum using compareTo()
    public static Integer max(Integer a, Integer b, Integer c) {

        Integer max = a;   // assume first is max

        if (b.compareTo(max) > 0) {
            max = b;
        }

        if (c.compareTo(max) > 0) {
            max = c;      // here 3rd becomes max
        }

        return max;
    }

    public static void main(String[] args) {

        // Test Case: Max number at 3rd position
        Integer result = max(30, 50, 120);

        System.out.println("Output: " + result);
    }
}

