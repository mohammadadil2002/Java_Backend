
import java.util.Arrays;
import java.util.List;

public class StreamAPIExp3 {

	public static void main(String[] args) {
		
		// Find the Even number and multiply by 10.
		
		List<Integer> num = Arrays.asList(3, 4, 6, 8, 9, 10, 33, 69, 100, 223, 220);
		
		num.stream().filter(i -> i % 2 == 0).map(i -> i * 10).forEach(i -> System.out.println(i));

	}

}
