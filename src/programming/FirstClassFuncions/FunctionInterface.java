package programming.FirstClassFuncions;
import java.util.function.BiFunction;
import java.util.function.Function;
import programming.FirstClassFuncions.interfaces.NoArgFunction;
import programming.FirstClassFuncions.interfaces.TriFunction;

public class FunctionInterface {
    public static void main(String[] args) {
        // one parameter: Function<T, R>
        Function<Integer, Integer> triple = MyMath::triple;
        Integer result = triple.apply(5);
        System.out.println("triple(5) = " + result);

        // two parameters: BiFunction<T, U, R>
        BiFunction<Integer, Integer, Integer> sum = MyMath::sum;
        Integer sumResult = sum.apply(10, 20);
        System.out.println("sum(10, 20) = " + sumResult);

        // three or more parameters: own interface
        TriFunction<Integer, Integer, Integer, Integer> multiply3 = MyMath::multiplyThreeNumbers;
        Integer multResult = multiply3.apply(2, 3, 4);
        System.out.println("multiply(2, 3, 4) = " + multResult);

        // currying: function that returns function (multiple params step by step)
        // parameters are passed step by step:
        // curriedMultiply is a function that returns a function that returns a function
        // that returns an integer
        Function<Integer, Function<Integer, Function<Integer, Integer>>> curriedMultiply =
                a -> b -> c -> a * b * c;
        // curriedMultiply is a function that returns a function that returns a function
        // that returns an integer
        Integer curriedResult = curriedMultiply.apply(2).apply(3).apply(4);
        // curriedResult is an integer
        System.out.println("curriedMultiply(2)(3)(4) = " + curriedResult);

        // no-arg function: NoArgFunction<R>
        NoArgFunction<String> hello = () -> "Hello, World!";
        System.out.println("hello.apply() = " + hello.apply());
    }
}
