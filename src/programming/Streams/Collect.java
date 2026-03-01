package programming.Streams;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Collector;
import java.util.Set;
import java.util.Map;
import java.util.function.Function;
import java.util.function.Predicate;

public class Collect {
    public static void main(String[] args) {
        List<String> courses = List.of("Spring","Spring", "Spring Boot", "API", "Microservices", "AWS", "PCF", "Azure", "Docker", "Kubernetes");

        // collect is a method that takes a Collector and returns a result
        // Collector is a functional interface that takes a Supplier, a BiConsumer, and a BiConsumer
        Collector<String, ?, List<String>> collector = Collectors.toList();

        // collect the courses into a list
        List<String> collectedCourses = courses.stream().collect(collector);
        System.out.println("collectedCourses = " + collectedCourses);

        // collect the courses into a set
        Set<String> collectedCoursesSet = courses.stream().collect(Collectors.toSet());
        System.out.println("collectedCoursesSet = " + collectedCoursesSet);

        // Joining the courses into a string, separated by a comma
        String joinedCourses = courses.stream().collect(Collectors.joining(", "));
        System.out.println("joinedCourses = " + joinedCourses);

        // Counting the number of courses
        Long numberOfCourses = courses.stream().collect(Collectors.counting());
        System.out.println("numberOfCourses = " + numberOfCourses);

        // Grouping the courses by the first letter
        Function<String, Character> getFirstLetter = course -> course.charAt(0);
        Map<Character, List<String>> groupedCourses = courses.stream().collect(Collectors.groupingBy(getFirstLetter));
        System.out.println("groupedCourses = " + groupedCourses);

        // Partitioning the courses by whether they contain the letter 'S'
        Predicate<String> containsS = course -> course.contains("S") || course.contains("s");
        Map<Boolean, List<String>> partitionedCourses = courses.stream().collect(Collectors.partitioningBy(containsS));
        System.out.println("partitionedCourses = " + partitionedCourses);
    }
}
