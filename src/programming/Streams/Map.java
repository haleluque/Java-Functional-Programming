package programming.Streams;    

import java.util.function.Function;
import java.util.List;

public class Map {
    public static void main(String[] args) {
        List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        Function<Integer, Integer> timesTwo = number -> number * 2;
        // map is a method that takes a Function and returns a Stream of the results of applying the Function to each element of the Stream
        numbers.stream().map(timesTwo).forEach(System.out::println);
        numbers.forEach(System.out::println);
    }
}
