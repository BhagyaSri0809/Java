package streamAPI;

import java.util.Arrays;
import java.util.stream.Collectors;

public class Capti {

	public static void main(String[] args) {
		String s="java is simple";
		
		String t=Arrays.stream(s.split("\\s+"))
						.map(u ->u.substring(0,1).toUpperCase()+u.substring(1))
						.collect(Collectors.joining(" "));
		System.out.println(t);
	}

}
