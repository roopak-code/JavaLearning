package predefined;

import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class FunctionDemo {

	public static void main(String[] args) {

		// Request: Find half value from given value

		Function<Integer, Double> halfValue = i -> i / 2.0;

		Double result = halfValue.apply(10);

		System.out.println(result);

		// Request: Given string should be converted to upper case

		Function<String, String> toUpperCase = String::toUpperCase;

		System.out.println(toUpperCase.apply("fhjgjhg"));

		// Null Check

		Function<String, String> nullCheck = str -> str == null ? "Enter valid values" : str;

		String r = nullCheck.andThen(toUpperCase).apply("This is for checking 2 functions executing one after another");
		String p = nullCheck.andThen(toUpperCase).apply(null);

		System.out.println(r);
		System.out.println(p);

		String a = nullCheck.compose(toUpperCase).apply("This is compose");

		System.out.println(a);

		/*
		 * String b = nullCheck.compose(toUpperCase).apply(null);
		 * 
		 * System.out.println(b);
		 */

		// static identity

		Function<Integer, Integer> identicalValue = Function.identity();

		System.out.println(identicalValue.apply(10));

		// Stream API
		// Stream object: From that, we need to collect all values as list

		Stream<String> names = Stream.of("one", "two", "three");

		List<String> values = names.map(Function.identity()).collect(Collectors.toList());
		System.out.println(values);
		
	}

}
