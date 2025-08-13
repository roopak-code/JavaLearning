package Collections;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class HashSetDemo {

	public static void main(String[] args) {

		// Declaration

		HashSet a = new HashSet();
		Set b = new HashSet();
		HashSet<String> c = new HashSet<String>();

		// Adding data/elements into HashSet

		a.add(100);
		a.add(15.36);
		a.add("Welcome");
		a.add(true);
		a.add('A');
		a.add(100);
		a.add(null);
		a.add(null);

		// Printing the data in HashSet
		System.out.println(a);

		// Removing an element

		a.remove(15.36);

		System.out.println("Printing the data from HashSet after removing element: " + a);

		// Inserting element is not possible HashSet
		// Accessing specific element is not possible

		ArrayList al = new ArrayList(a);
		System.out.println(al.get(2));
		
		System.out.println("-----------------");

		for (Object x : a) {
			System.out.println(x);
		}
		
		System.out.println("-----------------");

		Iterator it = a.iterator();

		while (it.hasNext()) {
			System.out.println(it.next());
		}
		
		// Multiple values cannot be removed. 
		
		System.out.println(a.size());
		
		System.out.println(a.isEmpty());
		
		a.clear();
		
		System.out.println(a);
		
		System.out.println(a.isEmpty());

	}

}
