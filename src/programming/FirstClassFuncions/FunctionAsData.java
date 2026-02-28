package programming.FirstClassFuncions;

import programming.FirstClassFuncions.interfaces.NoArgFunction;

public class FunctionAsData {

    protected static class Person {
        private String name;
        private Integer age;

        public Person(String name, Integer age) {
            this.name = name;
            this.age = age;
        }
    }

    protected static class DataLoader {
        public final NoArgFunction<Person> loadPerson;

        public DataLoader(Boolean isDevelopment) {
            this.loadPerson = isDevelopment ? this::loadPersonFake : this::loadPersonReal;
        }

        private Person loadPersonReal() {
            System.out.println("Loading person...");
            return new Person("John", 20);
        }

        private Person loadPersonFake() {
            System.out.println("Returning fake person...");
            return new Person("Fake Person", 60);
        }
    }

    public static void main(String[] args) {
        DataLoader dataLoader = new DataLoader(true);
        Person person = dataLoader.loadPerson.apply();
        System.out.println("Person = " + person.name + " " + person.age);

        dataLoader = new DataLoader(false);
        person = dataLoader.loadPerson.apply();
        System.out.println("Person = " + person.name + " " + person.age);
    }
}