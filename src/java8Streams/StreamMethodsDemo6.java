package java8Streams;

import java.util.HashSet;
import java.util.Set;

// anyMatch(), allMatch(), noneMatch()
public class StreamMethodsDemo6 {

	public static void main(String[] args) {

		Set<String> fruites = new HashSet<String>();

		fruites.add("One Apple");
		fruites.add("One Mango");
		fruites.add("Two Apples");
		fruites.add("More Grapes");
		fruites.add("Two Guavas");

		// anyMatch()
		boolean result=fruites.stream().anyMatch(value -> {
			return value.startsWith("One");
		});
		
		System.out.println(result);
		
		// allMatch()
		result=fruites.stream().allMatch(value -> {
			return value.startsWith("One");
		});
		
		System.out.println(result);
		
		// noneMatch()
		
		result=fruites.stream().noneMatch(value -> {
			return value.startsWith("Three");
		});
		
		System.out.println(result);
		
		

	}

}
