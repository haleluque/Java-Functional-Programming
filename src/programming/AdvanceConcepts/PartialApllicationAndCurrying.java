package programming.AdvanceConcepts;

import programming.FirstClassFuncions.interfaces.TriFunction;

import java.util.function.BiFunction;
import java.util.function.Function;

public class PartialApllicationAndCurrying {
    public static void main(String[] args) {
        TriFunction<Integer, Integer, Integer, Integer> add = (a, b, c) -> a + b + c;

        // Partial application is a function that returns a function that takes two arguments and returns an integer
        // In this case, we are partial applying the add function by passing the first argument
        // and returning a function that takes two arguments and returns an integer
        Function<Integer, BiFunction<Integer, Integer, Integer>> addPartial = (a) -> (b, c) -> add.apply(a, b, c);

        // add5 is a function that takes two arguments and returns an integer
        BiFunction<Integer, Integer, Integer> add5 = addPartial.apply(5);

        // add5.apply(10, 20) is the same as add.apply(5, 10, 20)
        System.out.println("add5.apply(10, 20) = " + add5.apply(10, 20));

        // addPartial2 is a function that returns a function that takes two arguments and returns an integer
        // In this case, we are partial applying the add function by passing the first two arguments
        // and returning a function that takes one argument and returns an integer
        BiFunction<Integer, Integer, Function<Integer, Integer>> addPartial2 = (a, b) -> (c) -> add.apply(a, b, c);

        // add5And10 is a function that takes one argument and returns an integer
        Function<Integer, Integer> add5And10 = addPartial2.apply(5, 10);

        // add5And10.apply(20) is the same as add.apply(5, 10, 20)
        System.out.println("add5And10.apply(20) = " + add5And10.apply(20));

        //Currying is a function that returns a function that takes one argument and returns a function that takes one argument and returns an integer
        Function<Integer, Function<Integer, Function<Integer, Integer>>> curriedAdd = (a) -> (b) -> (c) -> add.apply(a, b, c);

        // curriedAdd.apply(5).apply(10).apply(20) is the same as add.apply(5, 10, 20)
        System.out.println("curriedAdd.apply(5).apply(10).apply(20) = " + curriedAdd.apply(5).apply(10).apply(20));
    }
}