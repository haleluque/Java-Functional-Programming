package programming.AdvanceConcepts;

import java.util.Arrays;
import java.util.function.Function;

public class Composition {

    static class Employee {
        private String name;
        private Integer age;
        private String jobTitle;
        private Integer salary;

        public Employee(String name, Integer age, String jobTitle, Integer salary) {
            this.name = name;
            this.age = age;
            this.jobTitle = jobTitle;
            this.salary = salary;
        }

        public String getName() {
            return name;
        }

        public Integer getAge() {
            return age;
        }

        public String getJobTitle() {
            return jobTitle;
        }

        public Integer getSalary() {
            return salary;
        }
    }
    public static void main(String[] args) {
        Employee[] employees = {
            new Employee("John", 20, "Software Engineer", 100000),
            new Employee("Jane", 21, "Software Engineer", 200000),
            new Employee("Jim", 22, "Sales Manager", 300000),
            new Employee("Jill", 23, "Sales Manager", 400000),
            new Employee("Jack", 24, "Sales Manager", 500000),
            new Employee("Sarah", 25, "Software Engineer", 600000),
            new Employee("Tom", 26, "Product Manager", 120000),
            new Employee("Sam", 27, "QA Engineer", 90000),
            new Employee("Megan", 28, "DevOps Engineer", 130000),
            new Employee("Paul", 29, "UI/UX Designer", 110000),
            new Employee("Alex", 30, "Team Lead", 150000),
            new Employee("Lisa", 31, "HR Manager", 95000),
            new Employee("Mike", 32, "Marketing Specialist", 85000),
            new Employee("Angela", 33, "Business Analyst", 105000),
            new Employee("Kevin", 34, "Technical Writer", 70000),
        };

        //Example 1
        Function<Integer, Integer> timesTwo = x -> x * 2;
        Function<Integer, Integer> plusOne = x -> x + 1;

        // compose is a function that applies the first function to the result of the second function
        // so it will apply plusOne to the result of timesTwo
        Function<Integer, Integer> timesTwoAndPlusOne = plusOne.compose(timesTwo);
        // in this case, it will apply timesTwo to 5, then apply plusOne to the result (5 * 2 + 1 = 11)
        System.out.println("timesTwoAndPlusOne.apply(5) = " + timesTwoAndPlusOne.apply(5));

        // andThen is a function that applies the second function to the result of the first function
        // so it will apply timesTwo to the result of plusOne
        Function<Integer, Integer> timesTwoAndPlusOne2 = plusOne.andThen(timesTwo);
        // in this case, it will apply plusOne to 5, then apply timesTwo to the result ((5 + 1) * 2 = 12)
        System.out.println("timesTwoAndPlusOne2.apply(5) = " + timesTwoAndPlusOne2.apply(5));

        //Example 2
        Function<Employee, String> getName = Employee::getName;
        Function<String, String> reverseString = (str) -> new StringBuilder(str).reverse().toString();
        Function<String, String> toUpperCase = String::toUpperCase;

        // Complex function that gets the name of the employee, reverses it, and converts it to uppercase
        // andThen is a function that applies the second function to the result of the first function
        // so it will apply getName to the employee, then apply reverseString to the result, then apply toUpperCase to the result
        Function<Employee, String> getReversedNameAndUpperCase = getName.andThen(reverseString).andThen(toUpperCase);
        // in this case, it will apply getName to the employee, then apply reverseString to the result (John -> nhoJ), then apply toUpperCase to the result (nhoJ -> NHOJ)
        Arrays.stream(employees).forEach(employee -> System.out.println("getReversedNameAndUpperCase.apply(employee) = " + getReversedNameAndUpperCase.apply(employee)));
    }
}
