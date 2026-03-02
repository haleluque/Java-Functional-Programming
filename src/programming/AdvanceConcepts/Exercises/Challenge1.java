package programming.AdvanceConcepts.Exercises;

import java.util.Arrays;
import java.util.stream.IntStream;

public class Challenge1 {
    static int countLetters(String s) {
        return s.toCharArray().length;
    }

    static String getByIndex(String[] strings, int index) {
        return strings[index];
    }

    static int getIndexOfLargest(int[] numbers) {
        if (numbers == null || numbers.length == 0) {
            return -1;
        }
        // Keep maxIdx when its value is >= current; otherwise current (i) is the new max index
        return IntStream.range(0, numbers.length)
                .reduce((maxIdx, i) -> numbers[i] > numbers[maxIdx] ? i : maxIdx)
                .orElse(-1);
    }

    static String getLongestWord(String[] strings) {
        if (strings == null || strings.length == 0) {
            return null;
        }
        int[] lengths = Arrays.stream(strings).mapToInt(Challenge1::countLetters).toArray();
        return getByIndex(strings, getIndexOfLargest(lengths));
    }

    public static void main(String[] args) {
        String[] strings = {"apple", "banana", "cherry", "date", "elderberry"};
        System.out.println("getLongestWord(strings) = " + getLongestWord(strings));
    }
}
