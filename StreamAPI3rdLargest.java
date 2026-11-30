import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.Arrays;

public class StreamAPI3rdLargest {

    public static void main(String[] args) {

        List<Integer> input = Arrays.asList(12, 11, 14, 1, 9, 15, 16, 8, 5);

        // Find the 3rd Largest even salary from the given collections.

        Optional<Integer> optional = input.stream().filter(i -> i % 2 == 0).distinct().sorted((a, b) -> b - a).skip(2)
                .findFirst();

        System.out.println("3rd Largest Salary : " + optional.get());

    }
}
