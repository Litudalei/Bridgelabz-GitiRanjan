package Day13;

public class Second {

    
    public static Integer max(Integer a, Integer b, Integer c) {

        Integer max = a;   

        if (b.compareTo(max) > 0) {
            max = b;
        }

        if (c.compareTo(max) > 0) {
            max = c;
        }

        return max;
    }

    public static void main(String[] args) {

        
        Integer result = max(100, 30, 20);

        System.out.println("Output: " + result);
    }
}

