import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.stream.Collectors;

public class StreamAPIExp4 {

	public static void main(String[] args) {
		
		// Find the Duplicate elements in the collections.
		
		List<List<String>> input = Arrays.asList(
				Arrays.asList("Delhi", "Chennai", "Bangalore", "Mumbai", "Kolkata", "Jaipur"),
				Arrays.asList("Mumbai", "Ahemadabad", "Pune", "Delhi", "Jodhpur", "Hyderabad"));
		
		HashSet<String> set = new HashSet<String>();
		
		List<String> output = input.stream().flatMap(i -> i.stream()).filter(element -> !set.add(element)).collect(Collectors.toList());

		System.out.println(output);
		
	}

}
