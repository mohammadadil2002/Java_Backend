import java.util.List;
import java.util.stream.Collectors;
import java.util.Arrays;

public class StreamAPIExp5 {
    public static void main(String args[]){

        List<Integer> input = Arrays.asList(22, 33, 5, 6, 89, 90, 10, 33, 22, 90, 2, 1, 10, 5, 89, 44, 40);

        // Remove the Duplicate Elements from the collections.
        List<Integer> output = input.stream().distinct().collect(Collectors.toList());
        System.out.println(output);
    }
}
