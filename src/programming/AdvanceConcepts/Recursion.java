package programming.AdvanceConcepts;

public class Recursion {

    static void countDown(Integer n, Integer min) {
        // base case: when it needs to stop
        if (n < min) {
            System.out.println("Done!");
        } else {
            System.out.println(n);
            countDown(n - 1, min);
        }
    }

    static void countUp(Integer n, Integer max) {
        if (n > max) {
            System.out.println("Done!");
        } else {
            System.out.println(n);
            countUp(n + 1, max);
        }
    }

    public static void main(String[] args) {
        // Recursion is a function that calls itself
        // It needs to have a base case to stop the recursion, otherwise it will go into an infinite loop
        // It needs to have a way to call itself with different arguments
        countDown(10, 0);
        countUp(0, 10);
    }
}
