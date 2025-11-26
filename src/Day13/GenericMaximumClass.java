package Day13;

public class GenericMaximumClass<T extends Comparable<T>> {

    private T a, b, c;   
    public GenericMaximumClass(T a, T b, T c) {
        this.a = a;
        this.b = b;
        this.c = c;
    }

    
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

    
    public T testMaximum() {
        return max(a, b, c);
    }

    // Testing the Generic Class
    public static void main(String[] args) {

        // -------- GENERIC CLASS TEST CASES --------

        // Integer Test
        GenericMaximumClass<Integer> intTest =
                new GenericMaximumClass<>(10, 50, 20);
        System.out.println("Integer Max: " + intTest.testMaximum());

        // Float Test
        GenericMaximumClass<Float> floatTest =
                new GenericMaximumClass<>(4.5f, 2.2f, 9.8f);
        System.out.println("Float Max: " + floatTest.testMaximum());

        // String Test
        GenericMaximumClass<String> stringTest =
                new GenericMaximumClass<>("Apple", "Peach", "Banana");
        System.out.println("String Max: " + stringTest.testMaximum());
    }
}
