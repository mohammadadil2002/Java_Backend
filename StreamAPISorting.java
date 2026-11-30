import java.util.Arrays;
import java.util.List;

public class StreamAPISorting {

    public static void main(String args[]) {

        List<Integer> input = Arrays.asList(2, 1, 4, 6, 3, 10, 9, 5, 8, 7);

        // Sorting the elements the collections.
        input.stream().sorted().forEach(element -> System.out.println(element));

        // Sorting the elements the collections in Descending Order.
        input.stream().sorted((a, b) -> (b-a)).forEach(element -> System.out.println(element));
    }

}
