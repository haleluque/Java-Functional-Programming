package programming.FirstClassFuncions;

import java.util.function.Function;

public class HighOrderFunctionsExercise {
    public static void main(String[] args) {
        Function<Integer, Integer> fibonacci = n -> {
            // if (n == 1 || n == 2) {
            //     return 1;
            // }
        
            // return fibonacci.apply(n - 1) + fibonacci.apply(n - 2);
            int a = 1;
            int b = 1;
        
            if (n == 1) {
                return a;
            }
        
            if (n == 2) {
                return b;
            }
        
            for (int i = 0; i < n; i++) {
                int c = a + b;
                a = b;
                b = c;
            }
        
            return b;
        };

        Function<Function<Integer, Integer>, Function<Integer, Integer>> argIsNaturalNumber = (fibonacciFunc) -> {
            return (x) -> {
                if (x <= 0) {
                    return 1;
                }
                return fibonacciFunc.apply(x);
            };
        };

        Function<Integer, Integer> fibSafe = argIsNaturalNumber.apply(fibonacci);
        int result1 = fibSafe.apply(7);
        System.out.println("fibSafe.apply(7) = " + result1);
        int result2 = fibSafe.apply(-5);
        System.out.println("fibSafe.apply(-5) = " + result2);
    }
}
