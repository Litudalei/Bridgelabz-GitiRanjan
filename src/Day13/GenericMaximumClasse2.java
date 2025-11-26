package Day13;

import java.util.Arrays;
import java.util.Optional;

public class GenericMaximumClasse2<T extends Comparable<T>> {

    private T[] values;   // multiple values stored

    
    @SafeVarargs
    public GenericMaximumClasse2(T... values) {
        this.values = values;
    }

    
    public static <T> void printMax(T max) {
        System.out.println("Maximum value is: " + max);
    }

    
    @SafeVarargs
    public static <T extends Comparable<T>> Optional<T> max(T... values) {

        if (values == null || values.length == 0) {
            return Optional.empty();
        }

        Arrays.sort(values);  // ascending order

        return Optional.of(values[values.length - 1]); // last is max
    }

    
    public Optional<T> testMaximum() {
        Optional<T> result = max(values);
        result.ifPresent(GenericMaximumClasse2::printMax);
        return result;
    }

    // Test UC5
    public static void main(String[] args) {

        // Integer Test
        GenericMaximumClasse2<Integer> intTest =
                new GenericMaximumClasse2<>(10, 30, 50, 20);
        intTest.testMaximum();    // prints 50

        // Float Test
        GenericMaximumClass<Float> floatTest =
                new GenericMaximumClass<>(2.5f, 9.8f, 3.3f);
        floatTest.testMaximum();  // prints 9.8

        // String Test
        GenericMaximumClasse2<String> stringTest =
                new GenericMaximumClasse2<>("Apple", "Peach", "Banana", "Watermelon");
        stringTest.testMaximum(); 
    }
}

