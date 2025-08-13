package java8Streams;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class StreamMethodsDemo5 {

	public static void main(String[] args) {
		
		List<Integer> numbersList=Arrays.asList(1,2,3,4,5,6,7,8,9,10);
		
		List<Integer> sortedList = numbersList.stream().sorted().collect(Collectors.toList());
		
		System.out.println(sortedList); // Ascending Order
		
		List<Integer> reverseSortedList = numbersList.stream().sorted(Comparator.reverseOrder()).collect(Collectors.toList());
		
		System.out.println(reverseSortedList); // Descending Order
		
		List<String> vehiclesList = Arrays.asList("bus", "car", "bycycle", "bus", "car", "car", "bike");
		
		List<String> vehiles=vehiclesList.stream().sorted().collect(Collectors.toList());
		
		System.out.println(vehiles);
		

	}

}
