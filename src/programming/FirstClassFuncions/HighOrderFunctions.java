package programming.FirstClassFuncions;

import java.util.function.BiFunction;   
import java.util.function.Function;

public class HighOrderFunctions {
    public static void main(String[] args) {
        // first function to be passed to checkSecondArgIsNotZero
        BiFunction<Float, Float, Float> divide = (x, y) -> x / y;

        // second function that receives the "divide" function and returns a new function that checks if the second argument is not zero
        Function<BiFunction<Float, Float, Float>, BiFunction<Float, Float, Float>> checkSecondArgIsNotZero = (divideFunc) -> {
            return (x, y) -> {
                if (y == 0) {
                    System.out.println("Second argument cannot be zero");
                    return 0f;
                }
                return divideFunc.apply(x, y);
            };
        };

        // divideSafe is a function that divides x by y, but if y is zero, it returns 0
        // it is a high order function because it receives a function as a parameter (divide) and returns a new function (divideSafe)
        BiFunction<Float, Float, Float> divideSafe = checkSecondArgIsNotZero.apply(divide);
        System.out.println("divideSafe.apply(10, 2) = " + divideSafe.apply(10f, 2f));
        System.out.println("divideSafe.apply(10, 0) = " + divideSafe.apply(10f, 0f));
    }
}
