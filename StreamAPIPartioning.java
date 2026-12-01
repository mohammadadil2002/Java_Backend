import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class StreamAPIPartioning {

	public static void main(String[] args) {
		
		 List<String> list = Arrays.asList("Bangalore", "Pune", "Chennai", "Hyderabad", "Delhi", "Noida" ,"Mysore");
	        
         // Partitioning Collection into more than 6 and less than 6.
		 Map<Boolean, List<String>> output = list.stream().collect(Collectors.partitioningBy(w -> w.length()>6));
		 System.out.println(output);
	}

}
