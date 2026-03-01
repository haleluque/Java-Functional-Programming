package programming.Streams.Exercises;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.Map;
import java.util.function.Predicate;

public class Challenge2 {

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
        
        @Override
        public String toString() {
            return "Employee{" +
                    "name='" + name + '\'' +
                    ", age=" + age +
                    ", jobTitle='" + jobTitle + '\'' +
                    ", salary=" + salary +
                    '}';
        }
    }
    
    public static Map<Integer, String> numberToEnglish = Map.of(
        0, "zero",
        1, "one",
        2, "two",
        3, "three",
        4, "four",
        5, "five",
        6, "six",
        7, "seven",
        8, "eight",
        9, "nine"
    );
    
    public static List<String> filterAndTransform(List<Integer> numbers) {
        // Your code goes here
        Predicate<Integer> DIVISIBLE_BY_3 = num -> num % 3 == 0;
        return numbers
        .stream()
        .filter(DIVISIBLE_BY_3)
        .map(numberToEnglish::get)
        .toList();
    };
    
    public static void main(String[] args) {
        Employee[] employees = {
            new Employee("John", 20, "Software Engineer", 100000.0f),
            new Employee("Jane", 21, "Software Engineer", 200000.0f),
            new Employee("Jim", 22, "Sales Manager", 300000.0f),
            new Employee("Jill", 23, "Sales Manager", 400000.0f),
            new Employee("Jack", 24, "Sales Manager", 500000.0f),
            new Employee("Sarah", 25, "Software Engineer", 600000.0f),
            new Employee("Tom", 26, "Product Manager", 120000.0f),
            new Employee("Sam", 27, "QA Engineer", 90000.0f),
            new Employee("Megan", 28, "DevOps Engineer", 130000.0f),
            new Employee("Paul", 29, "UI/UX Designer", 110000.0f),
            new Employee("Alex", 30, "Team Lead", 150000.0f),
            new Employee("Lisa", 31, "HR Manager", 95000.0f),
            new Employee("Mike", 32, "Marketing Specialist", 85000.0f),
            new Employee("Angela", 33, "Business Analyst", 105000.0f),
            new Employee("Kevin", 34, "Technical Writer", 70000.0f)
        };
        List<Employee> employeesList = Arrays.asList(employees);

//        BinaryOperator<Float> sumSalaries = (a, b) -> a + b;
//        Predicate<Employee> IS_SOFTWARE_ENGINEER = employee -> employee.getJobTitle().equals("Software Engineer");
//        Float totalSoftwareEngineersSalaries = employeesList
//                                                    .stream()
//                                                    .filter(IS_SOFTWARE_ENGINEER)
//                                                    .map(Employee::getSalary)
//                                                    .reduce(0.0f, sumSalaries);
//        System.out.println("sumSoftwareEngineersSalaries = " + totalSoftwareEngineersSalaries);
//
//        Long numberOfSoftwareEngineers = employeesList
//                                            .stream()
//                                            .filter(IS_SOFTWARE_ENGINEER)
//                                            .collect(Collectors.counting());
//        System.out.println("numberOfSoftwareEngineers = " + numberOfSoftwareEngineers);
//
//        Float averageSoftwareEngineersSalary = totalSoftwareEngineersSalaries / numberOfSoftwareEngineers;
//        System.out.println("averageSoftwareEngineersSalary = " + averageSoftwareEngineersSalary);


        Map<String, Float> averageSalaryByJobTitle = 
        employeesList
            .stream()
            .collect(Collectors.groupingBy(
                Employee::getJobTitle,
                //Instead of saving a list of employees, use the downstream collector Collectors.averagingDouble(Employee::getSalary) to keep the average salary of each group.
                Collectors.averagingDouble(Employee::getSalary)
            )) //Result is a Map<String, Double>
            .entrySet() //Get the entry set of the Map, in order to convert it to a stream
            .stream()
            .collect(Collectors.toMap(
                //Get the key of the Map, which is the job title
                Map.Entry::getKey,
                //Get the value of the Map, which is the average salary, casting it from Double to Float
                entry -> entry.getValue().floatValue()
            ));
        averageSalaryByJobTitle.forEach((jobTitle, avgSalary) -> System.out.println(jobTitle + " = " + avgSalary));
    }
}
