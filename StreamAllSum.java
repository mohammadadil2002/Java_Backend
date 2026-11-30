import java.util.Arrays;
import java.util.Arrays;
import java.util.List;

public class StreamAllSum {

    public static void main(String[] args) {

        List<Integer> input = Arrays.asList(12, 11, 14, 10, 9, 15, 16, 8, 5);

        // Find sum of all numbers.

        int sum = input.stream().reduce(0, (a, b) -> (a + b));

        System.out.println("Sum of all numbers : " + sum);
    }

}
