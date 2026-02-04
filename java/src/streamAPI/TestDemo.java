package streamAPI;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class TestDemo {

	public static void main(String[] args) {
		List<String>strings=Arrays.asList("apple","banana","orange","grape");
		char searchChar='A';
		List<String>upperCaseStrings=strings.stream()
											.map(String::toUpperCase)
											.collect(Collectors.toList());
		
		long count=strings.stream()
						  .filter(s ->s.toUpperCase().contains(String.valueOf(searchChar)))
						  .count();
		
		System.out.println("UpperCase Strings: "+upperCaseStrings);
		System.out.println("Number of strings containing: "+searchChar+"-"+count);
		
	}

}
