package java8Streams;

import java.util.Arrays;
import java.util.List;

public class MapDemo3 {

	public static void main(String[] args) {
		
		List<Integer> numberList=Arrays.asList(2,3,4,5);
		
		numberList.stream().map(num -> num *3).forEach(a -> System.out.println(a));
		
		numberList.stream().map(num -> num *3).forEach(System.out::println);

	}

}
