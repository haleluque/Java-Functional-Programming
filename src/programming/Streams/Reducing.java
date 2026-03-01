package programming.Streams;

import java.util.List;
import java.util.function.BinaryOperator;

public class Reducing {
    public static void main(String[] args) {
        List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

        // BinaryOperator is a function that takes two arguments and returns a result
        BinaryOperator<Integer> sum = (a, b) -> a + b;
        // reduce is a method that takes a BinaryOperator and returns a single result, applying the operation to the elements of the stream
        Integer sumResult = numbers.stream().reduce(0, sum);
        System.out.println("sumResult = " + sumResult);
    }
}
