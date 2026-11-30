import java.util.List;
import java.util.Arrays;
import java.util.Optional;


public class StreamAPILargest {
    public static void main(String args[]){
        
        List<Integer> input = Arrays.asList(9000, 15000, 13000, 12000, 10000, 13000, 9000, 15000, 16000);

        // Find the Second Largest Salary from the Colections.
        Optional <Integer> optional =input.stream().distinct().sorted((a,b) -> b-a).skip(1).findFirst();

        System.out.println("Second largest salary is : " + optional.get());
    }
}
