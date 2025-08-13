package java8Streams;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;


// findAny(), findFirst()
public class StreamMethodsDemo7 {

	public static void main(String[] args) {
		
		List<String> stringList = Arrays.asList("one", "two", "three","four");
		
		Optional<String> a=stringList.stream().findAny();
		
		System.out.println(a.get());
		
		Optional<String> b=stringList.stream().findFirst();
		System.out.println(b.get());

	}

}
