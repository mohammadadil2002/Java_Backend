import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.Arrays;


public class StreamMax {
    
    public static void main(String[] args) {

        List<Integer> input = Arrays.asList(12, 11, 14, 10, 9, 15, 16, 8, 5);

        // Find the minimum numbers from the collections.
        Optional<Integer> optional = input.stream().distinct().max((a, b) -> a - b);

        System.out.println("Minimum number of collection : " + optional.get());

    }

}
