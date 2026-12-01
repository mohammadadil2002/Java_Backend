import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;

public class StreamAPIMaxString {

    public static void main(String[] args) {

        // Q1. Find the unique cities from the both collections.
        // Q2. Find the maximum String from the collections.
        List<String> list1 = Arrays.asList("Bangalore", "Delhi", "Pune", "Chennai", "Hyderabad");
        List<String> list2 = Arrays.asList("Mysore", "Delhi", "Pune", "Kolkata", "Noida");

        // Stream.concat(list1.stream(), list2.stream()).distinct().forEach(w ->
        // System.out.println(w));
        Optional<String> output = Stream.concat(list1.stream(), list2.stream())
                .max(Comparator.comparingInt(w -> w.length()));

        System.out.println("MAximum String is : " + output.get());
    }

}
