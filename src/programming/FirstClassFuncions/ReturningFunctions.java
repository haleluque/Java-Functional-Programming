package programming.FirstClassFuncions;

import programming.FirstClassFuncions.interfaces.NoArgFunction;
import java.util.function.Function;

public class ReturningFunctions {
    public static void main(String[] args) {
        NoArgFunction<NoArgFunction<String>> createGreetingFunction = () -> () -> "Hello, World!";
        NoArgFunction<String> greetFunction = createGreetingFunction.apply();
        System.out.println(greetFunction.apply());

        // Returning a function from a function
        // createMultiplier is a function that returns a function that multiplies a number by 2
        // timesTwo is a function that multiplies 5 by 2
        Function<Integer, Integer> timesTwo = MyMath.createMultiplier(2);
        System.out.println("timesTwo.apply(5) = " + timesTwo.apply(5));

        Function<Integer, Integer> timesThree = MyMath.createMultiplier(3);
        System.out.println("timesThree.apply(5) = " + timesThree.apply(5));

        Function<Integer, Integer> timesFour = MyMath.createMultiplier(4);
        System.out.println("timesFour.apply(5) = " + timesFour.apply(5));
    }
}
