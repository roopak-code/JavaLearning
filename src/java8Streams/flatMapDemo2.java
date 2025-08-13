package java8Streams;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class flatMapDemo2 {

	public static void main(String[] args) {
		
		List<String> teamA=Arrays.asList("Scott", "David","John");
		List<String> teamB=Arrays.asList("Mary", "Luna","Tom");
		List<String> teamC=Arrays.asList("Ken", "Jony","Kitty");
		
		List<List<String>>players = new ArrayList<List<String>>();
		
		players.add(teamA);
		players.add(teamB);
		players.add(teamC);
		
		// Before Java 8
		
		for (List<String> x:players) {
			for (String name:x)
			System.out.println(name);
		}
		
		//Using Streams and flatMap() 
		
		List<String> names=players.stream().flatMap(pList -> pList.stream()).collect(Collectors.toList());
		
		System.out.println(names);

	}

}
