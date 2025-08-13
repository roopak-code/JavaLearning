package java8Streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class flatMapDemo1 {

	public static void main(String[] args) {
		
		// map()
		List<Integer> list1=Arrays.asList(1,2,3,4,6,5);
		
		List<Integer> list2=list1.stream().map(n -> n+2).collect(Collectors.toList());
		
		System.out.println(list2);
		
		//flatMap()
		
		List<Integer> a=Arrays.asList(1,2);
		List<Integer> b= Arrays.asList(3,4);
		List<Integer> c=Arrays.asList(5,6);
		
		List<List<Integer>> finalList=Arrays.asList(a,b,c);
		
		List<Integer> y=finalList.stream().flatMap(x ->x.stream().map(n -> n+5)).collect(Collectors.toList());
		
		System.out.println(y);

	}

}
