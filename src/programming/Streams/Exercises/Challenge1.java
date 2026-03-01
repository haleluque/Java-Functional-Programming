package programming.Streams.Exercises;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.function.BinaryOperator;
import java.util.function.Predicate;

public class Challenge1 {

    public static class Person {
        private String name;
        private int age;

        public Person(String name, int age) {
            this.name = name;
            this.age = age;
        }

        public String getName() {
            return name;
        }

        public int getAge() {
            return age;
        }
    }

    public static class Car {
        private final String model;
        private final String color;
        private final Float price;

        public Car(String model, String color, Float price) {
            this.model = model;
            this.color = color;
            this.price = price;
        }

        public String getModel() {
            return model;
        }

        public String getColor() {
            return color;
        }

        public Float getPrice() {
            return price;
        }

        @Override
        public String toString() {
            return "Car{" +
                    "model='" + model + '\'' +
                    ", color='" + color + '\'' +
                    ", price=" + price +
                    '}';
        }
    }

    public static class Employee {
        private final String name;
        private final int age;
        private final String jobTitle;
        private final Float salary;

        public Employee(String name, int age, String jobTitle, Float salary) {
            this.name = name;
            this.age = age;
            this.jobTitle = jobTitle;
            this.salary = salary;
        }
        
        public String getName() {
            return name;
        }

        public int getAge() {
            return age;
        }
        
        public String getJobTitle() {
            return jobTitle;
        }

        public Float getSalary() {
            return salary;
        }   
    }

    public static void main(String[] args) {
        Person[] people = {
            new Person("John", 20),
            new Person("Jane", 21),
            new Person("Jim", 22),
            new Person("Jill", 23),
            new Person("Jack", 24),
            new Person("Jill", 25),
        };
        List<Person> peopleList = Arrays.asList(people);

        // Get a list of the names of the people
        List<String> peoplesNmaes = peopleList
                                        .stream()
                                        .filter(person -> person.getAge() >= 20)
                                        .map(Person::getName)
                                        .collect(Collectors.toList());
        System.out.println("peoplesNmaes = " + peoplesNmaes);

        Car[] cars = {
            new Car("Toyota", "Red", 10000.0f),
            new Car("Ford", "Blue", 20000.0f),
            new Car("Chevy", "Green", 30000.0f),
            new Car("Audi", "Black", 40000.0f),
            new Car("BMW", "White", 50000.0f),
            new Car("Mercedes", "Blue", 60000.0f),
        };
        List<Car> carsList = Arrays.asList(cars);

        // Get a list of the blue cars
        Predicate<Car> IS_BLUE = car -> car.getColor().equals("Blue");
        List<Car> blueCars = carsList
                                .stream()
                                .filter(IS_BLUE)
                                .collect(Collectors.toList());
        System.out.println("blueCars = " + blueCars.toString());

        Employee[] employees = {
            new Employee("John", 20, "Software Engineer", 100000.0f),
            new Employee("Jane", 21, "Software Engineer", 200000.0f),
            new Employee("Jim", 22, "Software Engineer", 300000.0f),
            new Employee("Jill", 23, "Software Engineer", 400000.0f),
            new Employee("Jack", 24, "Software Engineer", 500000.0f),
            new Employee("Jill", 25, "Software Engineer", 600000.0f),
        };
        List<Employee> employeesList = Arrays.asList(employees);

        // Sum all the salaries of the employees
        BinaryOperator<Float> sumSalaries = (a, b) -> a + b;
        Float sumAllSalaries = employeesList.stream()
                                            .map(Employee::getSalary)
                                            .reduce(0.0f, sumSalaries);
        System.out.println("sumAllSalaries = " + sumAllSalaries);
    }
}
