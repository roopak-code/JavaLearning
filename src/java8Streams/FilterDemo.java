package java8Streams;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class FilterDemo {

	public static void main(String[] args) {
		
		/*
		 * List<Integer> a=new ArrayList<Integer>();
		 * 
		 * a.add(1); a.add(2); a.add(25); a.add(20); a.add(50); a.add(35);
		 */
		
		List<Integer> numbersList=Arrays.asList(10,15,20,25,30);
		
		List<Integer> evenNumbersList=new ArrayList<Integer>();
		
		// Without using streams
		
		for (int n:numbersList) {
			if (n%2==0)
				evenNumbersList.add(n);
		}
		
		System.out.println(evenNumbersList);
		
		// With Streams
		
		evenNumbersList=numbersList.stream().filter(n -> n%2==0).collect(Collectors.toList());
		System.out.println(evenNumbersList);
		
		numbersList.stream().filter(n -> n%2==0).forEach(n ->System.out.println(n));
	}

}
;
