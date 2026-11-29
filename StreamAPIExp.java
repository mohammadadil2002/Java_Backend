import java.util.List;
import java.util.stream.Collectors;
import java.util.Arrays;





public class StreamAPIExp {
    public static void main(String args[]){

        List<String> input = Arrays.asList("Ahemadabad", "DElhi", "Mumbai", "Kolkata", "Chennai", "Bangalore");

        List<String> output = input.stream().filter(w -> w.startsWith("A")).map(w -> w.toLowerCase()).collect(Collectors.toList());
        System.out.println(output);
    }
}
