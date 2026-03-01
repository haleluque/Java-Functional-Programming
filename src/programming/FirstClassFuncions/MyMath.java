package programming.FirstClassFuncions;

import java.util.function.BiFunction;
import java.util.function.Function;

public class MyMath {
    public static Integer triple(Integer number) {
        return number * 3;
    }

    public static Integer sum(Integer a, Integer b) {
        return a + b;
    }

    public static Integer subtract(Integer a, Integer b) {
        return a - b;
    }

    public static Integer multiply(Integer a, Integer b) {
        return a * b;
    }

    public static Integer multiplyThreeNumbers(Integer a, Integer b, Integer c) {
        return a * b * c;
    }

    public static Integer combine2and3(BiFunction<Integer, Integer, Integer> combineFunction) {
        return combineFunction.apply(2, 3);
    }

    public static Function<Integer, Integer> createMultiplier(Integer multiplier) {
        return number -> number * multiplier;
    }
}
