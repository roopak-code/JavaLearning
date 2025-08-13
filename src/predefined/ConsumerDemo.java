package predefined;

import java.util.ArrayList;
import java.util.List;
import java.util.function.*;

public class ConsumerDemo {

	public static void main(String[] args) {
		
		// List of value : names : abc,xyz,pqr
		// print all in upper case
		
		List <String> names=List.of("abc","xyz","pqr");
		
		Consumer<String> printInUpperCase = str -> System.out.println(str.toUpperCase() );
		
		printInUpperCase.accept("jhjhf");
		
		names.forEach(printInUpperCase);
		
		List<String> newValues=new ArrayList<String>();
		
		Consumer<String> addToList = str -> newValues.add(str.toUpperCase());
		
		names.forEach(addToList);
		
		System.out.println(newValues);
		
		
	}
	
	

}
