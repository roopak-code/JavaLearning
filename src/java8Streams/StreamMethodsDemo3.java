package java8Streams;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class StreamMethodsDemo3 {

	public static void main(String[] args) {
		
		List<String> stringList=Arrays.asList("A","B","C","1","2","3");
		
		// reduce()
		Optional<String> a=stringList.stream().reduce((value, combinedValue) -> {
			return combinedValue+value;
		});
		
		System.out.println(a.get());
				

	}

}
