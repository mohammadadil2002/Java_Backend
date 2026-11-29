import java.util.Arrays;
import java .util.List;
import java.util.stream.Collectors;

public class StreamAPIExp1 {
    public static void main(String args[]){
        List<String> input = Arrays.asList("Ahemadabad", "Delhi", "Mumbai", "Kolkata", "Basti", "Banaras", "Bangalore");

      List<String> output = input.stream().filter(w -> w.startsWith("B") && w.length() > 5).collect(Collectors.toList());
        System.out.println(output);
    }
}
