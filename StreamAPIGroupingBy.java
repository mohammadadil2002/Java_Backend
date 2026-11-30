import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class StreamAPIGroupingBy {

    public static void main(String[] args) {

        List<String> input = Arrays.asList("Bangalore", "Pune", "Chennai", "Hyderabad", "Delhi", "Noida", "Mysore");

        // Group the city by their length.
        // Map<Integer, List<String>> output =
        // input.stream().collect(Collectors.groupingBy(w -> w.length()));
        // System.out.println(output);

        // Group the city by their length and whose length is more than 6.
        Map<Integer, List<String>> output = input.stream().filter(w -> w.length() > 6)
                .collect(Collectors.groupingBy(w -> w.length()));
        System.out.println(output);
    }

}
