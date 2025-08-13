package Collections;

import java.util.LinkedList;

public class LinkedListDemo3 {

	public static void main(String[] args) {
		
		LinkedList x=new LinkedList();
		
		x.add("dog");
		x.add("dog");
		x.add("cat");
		x.add("horse");
		
		System.out.println(x);
		
		x.addFirst("Tiger");
		x.addLast("Elephant");
		
		System.out.println(x);
		
		System.out.println(x.getFirst());
		System.out.println(x.getLast());
		
		x.removeFirst();
		x.removeLast();
		
		System.out.println(x);
		

	}

}
