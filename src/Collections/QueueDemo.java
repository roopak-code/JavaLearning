package Collections;

import java.util.PriorityQueue;

public class QueueDemo {

	public static void main(String[] args) {
		
		PriorityQueue a= new PriorityQueue();
		
		// Adding Elements add(), offer()
		
		a.add('A');
		a.add('B');
		a.add('C');
		a.add('C');
		
		System.out.println(a);
		
		// get head element element() or peek()
		
		System.out.println(a.element()); // returns noSuchElement exception if queue is empty
		System.out.println(a.peek()); // returns null  if queue is empty
		
		// return and remove the element remove() or poll()
		
		System.out.println(a.remove());
		System.out.println(a);
		
		System.out.println(a.poll());
		System.out.println(a);
		
		
		
		

	}

}
