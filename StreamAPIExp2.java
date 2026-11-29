import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class StreamAPIExp2 {

	public static void main(String[] args) {


		List<List<String>> input = Arrays.asList(Arrays.asList("Mumbai", "Bangalore"), Arrays.asList("Chennai", "Hyderabad"), Arrays.asList("Banaras", "Delhi"), Arrays.asList("Jaipur", "Heryana"));
		
		System.out.println("2D : " + input);
		
		List<String> flattenList = input.stream().flatMap(list -> list.stream()).collect(Collectors.toList());
        
		System.out.println("1D : " + flattenList);
		
		flattenList.stream().filter(w -> w.startsWith("B")&& w.length()>5).map(w ->w.toUpperCase()).forEach(word -> System.out.println(word));
	}

}