package Collections;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ArrayListDemo {

	public static void main(String[] args) {

		// Declaration
		ArrayList a = new ArrayList();

		List b = new ArrayList();

		ArrayList<Integer> c = new ArrayList<Integer>();

		// Adding data into array list

		a.add(100);
		a.add(10.5);
		a.add("Welcome");
		a.add('A');
		a.add(true);
		a.add(100);
		a.add(null);
		a.add(null);

		// Size of ArrayList

		System.out.println(a.size());

		// Printing ArrayList

		System.out.println("Printing the data from ArrayList: " + a);

		// Removing a object/element from ArrayList

		a.remove(5);

		System.out.println("Printing the data from ArrayList after removing duplicate: " + a);

		// Inserting a element

		a.add(5, "Test");
		System.out.println("Printing the data from ArrayList after inserting the new element: " + a);

		// Updating the element

		a.set(5, "Java Learning");
		System.out.println("Printing the data from ArrayList after updating th element: " + a);

		// Getting a specific object from ArrayList

		System.out.println(a.get(2));

		System.out.println("--------------------");

		// Reading all the elements from array list

		// using normal for loop

		for (int i = 0; i < a.size(); i++) {

			System.out.println(a.get(i));
		}

		System.out.println("--------------------");

		// using enhanced or for each loop
		
		for(Object x:a) {
			System.out.println(x);			
		}
		
		// By using iterator
		
		System.out.println("--------------------");
				
		Iterator it=a.iterator();
		
		while (it.hasNext()) {
			System.out.println(it.next());
		}
		
		
		// Checking array list empty or not
		
		System.out.println(a.isEmpty());
		
		//remove all the data from array list
		
		ArrayList myList2=new ArrayList();
		
		myList2.add("Java Learning");
		
		myList2.add(10.5);
		
		myList2.add(true);
		
		a.removeAll(myList2);
		
		System.out.println(a);
		
		myList2.clear();
		
		System.out.println(myList2);
		
		System.out.println(myList2.isEmpty());


	}

}
