package programming.Streams;

import java.util.List;
import java.util.function.Predicate;        
import java.util.function.Function;
import java.util.Arrays;

public class Filter {
    public static void main(String[] args) {
        List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        // Predicate is a function that takes an argument and returns a boolean
        Predicate<Integer> isEven = number -> number % 2 == 0;
        // filter is a method that takes a Predicate and returns a Stream of the elements that satisfy the Predicate
        numbers.stream().filter(isEven).forEach(System.out::println);

        String[] courses = {"Spring", "Spring Boot", "API", "Microservices", "AWS", "PCF", "Azure", "Docker", "Kubernetes"};

        // High order function to filter courses using isLongerThan with a given length
        Function<Integer, Predicate<String>> isLongerThan = (minLength) -> (x) -> x.length() > minLength;
        // specific implementation of the isLongerThan function with a given length
        Predicate<String> isLongerThan6 = isLongerThan.apply(6);
        String[] longCourses = Arrays.stream(courses).filter(isLongerThan6).toArray(String[]::new);
        Arrays.stream(longCourses).forEach(System.out::println);
    }
}
