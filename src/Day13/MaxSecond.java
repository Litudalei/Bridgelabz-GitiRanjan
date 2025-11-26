package Day13;
public class MaxSecond {

    // Method to find maximum using compareTo()
    public static Integer max(Integer a, Integer b, Integer c) {

        Integer max = a;   // assume first is max

        if (b.compareTo(max) > 0) {
            max = b;      // here second becomes max
        }

        if (c.compareTo(max) > 0) {
            max = c;
        }

        return max;
    }

    public static void main(String[] args) {

        // Test Case: Max number at 2nd position
        Integer result = max(20, 100, 50);

        System.out.println("Output: " + result);
    }
}

