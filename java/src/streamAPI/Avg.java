package streamAPI;

import java.util.Arrays;
import java.util.List;
import java.util.OptionalDouble;

public class Avg {

	public static void main(String[] args) {		
		List<Integer>numbers=Arrays.asList(1,2,3,4,5,6);
		
		OptionalDouble Avg=numbers.stream()
								  .mapToDouble(n ->Math.pow(n,3))
								  .average();
		
		if(Avg.isPresent()) {
			System.out.println("Average of cubes: "+Avg.getAsDouble());
		}else {
			System.out.println("List is empty");
		}
	}

}
