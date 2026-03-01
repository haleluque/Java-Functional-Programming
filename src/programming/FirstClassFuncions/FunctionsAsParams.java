package programming.FirstClassFuncions;

public class FunctionsAsParams {
    public static void main(String[] args) {
        // combine2and3 is a function that takes a BiFunction<Integer, Integer, Integer> and returns an integer
        // executes the passed function with 2 and 3 as arguments
        System.out.println("combine2and3(MyMath::sum) = " + MyMath.combine2and3(MyMath::sum));
        System.out.println("combine2and3(MyMath::multiplyThreeNumbers) = " + MyMath.combine2and3(MyMath::multiply));

        // Passing a lambda expression as a parameter
        System.out.println("combine2and3(lambda expression) = " + MyMath.combine2and3((x, y) -> 2 * x + 2 * y));
    }
}
