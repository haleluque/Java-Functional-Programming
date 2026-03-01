package programming.FirstClassFuncions;

import java.util.function.Function;
import java.util.function.BiFunction;

public class LambaExample {
    public static void main(String[] args) {
        Function<Integer, Integer> absoluteValue = x -> x < 0 ? -x : x;
        System.out.println("absoluteValue.apply(-5) = " + absoluteValue.apply(-5));
        System.out.println("absoluteValue.apply(5) = " + absoluteValue.apply(5));

        BiFunction<Integer, Integer, Integer> sum = (a, b) -> a + b;
        System.out.println("sum.apply(10, 20) = " + sum.apply(10, 20));
    }
}
