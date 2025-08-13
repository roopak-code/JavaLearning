package Collections;

import java.util.Iterator;
import java.util.LinkedList;

public class LinkedListDemo {

	public static void main(String[] args) {

		LinkedList a = new LinkedList();

		LinkedList<Integer> b = new LinkedList<Integer>();
		
		// Adding elements 
		a.add(10);
		a.add("Welcome");
		a.add(16.3);
		a.add('A');
		a.add(false);
		a.add(null);
		
		System.out.println(a);
		
		System.out.println(a.size());
		
		//Removing by passing index
		a.remove(3);
		
		System.out.println(a);
		
		// Removing by passing object value
		a.remove(16.3);
		System.out.println(a);
		
		a.add(3, 'A');
		
		System.out.println(a);
		
		a.set(2, true);
		System.out.println(a);
		
		System.out.println(a.get(3));
		
		System.out.println(a.contains('A'));
		System.out.println(a.contains(200));
		
		System.out.println(a.isEmpty());
		
		for (int i=0;  i<a.size(); i++) {
			System.out.println(a.get(i));
		}
		
		for (Object x:a) {
			System.out.println(x);
		}
		
		Iterator it=a.iterator();
		
		while  (it.hasNext()) {
			System.out.println(it.next());
		}

	}

}
