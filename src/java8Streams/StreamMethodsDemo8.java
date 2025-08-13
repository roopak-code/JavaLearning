package java8Streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StreamMethodsDemo8 {

	public static void main(String[] args) {
		
		List <String> animalList=Arrays.asList("Dog", "Cat", "Elepant");
		
		List<String> birdsList= Arrays.asList("Peacock", "Parrot", "Crow");
		
		Stream<String> stream1=animalList.stream();
		Stream<String> stream2=birdsList.stream();
		
		List<String> list=Stream.concat(stream1, stream2).collect(Collectors.toList());
		
		for(String a:list) {
			System.out.println(a);
		}
		
	}

}
