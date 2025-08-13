package java8Streams;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class MapDemo1 {

	public static void main(String[] args) {
		
		List<String> vehicles=Arrays.asList("bus", "car","bicycle","flight","train");
		
		List<String> vehiclesListInUpperCase=new ArrayList<String>();
		
		// Without using streams
		for (String name:vehicles)
		{
			vehiclesListInUpperCase.add(name.toUpperCase());
		}
		
		System.out.println(vehiclesListInUpperCase);
		
		// By using Streams
		
		vehiclesListInUpperCase=vehicles.stream().map(str -> str.toUpperCase()).collect(Collectors.toList());
		System.out.println(vehiclesListInUpperCase);

	}

}
