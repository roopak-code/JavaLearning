package Collections;

import java.util.Collections;
import java.util.LinkedList;

public class LinkedListDemo2 {

	public static void main(String[] args) {
		
		LinkedList b=new LinkedList();
		
		b.add("X");
		b.add("B");
		b.add("C");
		b.add("D");
		
		LinkedList a=new LinkedList();
		a.addAll(b);
		System.out.println(a);
		
		a.removeAll(b);
		System.out.println(a);
		
		Collections.sort(b);
		
		System.out.println(b);
		
		Collections.sort(b, Collections.reverseOrder());
		System.out.println(b);
		
		Collections.shuffle(b);
		System.out.println(b);
		
		

	}

}
