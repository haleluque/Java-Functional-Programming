package programming.Streams;

import java.util.List;

public class LambdaStreamExamples {

	public static void main(String[] args) {
		var numbers = List.of(1, 2, 3, 4, 5, 6, 7, 15, 25, 22, 40);
		var courses = List.of("API", "Spring", "Spring boot", "Lambda", "Functional Programming");
		printAllNumbersInListFunctional(numbers);
		printEvenNumbersInListFunctional(numbers);
		printSquareForEvenNumbersInListFunctional(numbers);
		printOddNumbersInListFunctional(numbers);
		printAllCourses(courses);
		printSpringCourses(courses);
		print4LettersLengthCourses(courses);
		printLengthOfEachCourses(courses);
	}	

	private static void printAllNumbersInListFunctional(List<Integer> numbers) {
		// method reference, for each number, call the sysout method
		numbers.stream().forEach(System.out::println);
	}

	private static void printEvenNumbersInListFunctional(List<Integer> numbers) {
		// filtering with lambda expression
		numbers.stream().filter(number -> number % 2 == 0).forEach(System.out::println);
	}
	
	private static void printSquareForEvenNumbersInListFunctional(List<Integer> numbers) {
		//using map to operate the numnbers before the printing
		numbers.stream().filter(number -> number % 2 == 0).map(number -> number * number).forEach(System.out::println);
	}

	private static void printOddNumbersInListFunctional(List<Integer> numbers) {
		// filtering with lambda expression
		numbers.stream().filter(number -> number % 2 != 0).forEach(System.out::println);
	}

	private static void printAllCourses(List<String> courses) {
		courses.stream().forEach(System.out::println);
	}

	private static void printSpringCourses(List<String> courses) {
		courses.stream().filter(course -> course.contains("Spring")).forEach(System.out::println);
	}

	private static void print4LettersLengthCourses(List<String> courses) {
		courses.stream().filter(course -> course.length() >= 4).forEach(System.out::println);
	}
	
	private static void printLengthOfEachCourses(List<String> courses) {
		courses.stream().forEach(course -> System.out.println(course + ": " + course.length()));
	}
}
