package java8Streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

//Non Terminal - distinct(), limit()
//Terminal - count(),forEach(),collect()
public class StreamMethodsDemo1 {

	public static void main(String[] args) {

		List<String> vehiclesList = Arrays.asList("bus", "car", "bycycle", "bus", "car", "car", "bike");

		// distinct
		List<String> distinctVehicles = vehiclesList.stream().distinct().collect(Collectors.toList());

		System.out.println(distinctVehicles);

		vehiclesList.stream().distinct().forEach(value -> System.out.println(value));
		
		// count
		
		long a=vehiclesList.stream().distinct().count();
		
		System.out.println(a);
		
		// limit
		
		List<String> limited=vehiclesList.stream().limit(3).collect(Collectors.toList());
		System.out.println(limited);
		

	}

}
