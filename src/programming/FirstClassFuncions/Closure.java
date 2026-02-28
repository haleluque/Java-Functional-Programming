package programming.FirstClassFuncions;

import programming.FirstClassFuncions.interfaces.NoArgFunction;

public class Closure {
    public static void main(String[] args) {
        // Closure is a function that returns a function that has access to the outer scope
        // The outer scope is the scope of the function that returns the function
        // The inner function has access to the outer scope because it is created in the outer scope
        // The inner function is a closure because it has access to the outer scope

        // the function that is returned is a closure because it has access to variable name which is defined in the outer scope
        NoArgFunction<NoArgFunction<String>> createGreeter = () -> {
            String name = "John";
            return () -> "Hello, " + name;
        };

        // the function greeter still has access to variable name even though the outer function has finished executing
        NoArgFunction<String> greeter = createGreeter.apply();
        System.out.println(greeter.apply());
    }
}
