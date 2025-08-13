package Collections;

import java.util.HashSet;
import java.util.LinkedHashSet;

public class LinkedHashSetDemo {

	public static void main(String[] args) {
		
		LinkedHashSet a=new LinkedHashSet();
		
		HashSet b=new HashSet();
		
		a.add(100);
		a.add(200);
		a.add(300);
		a.add(400);
		
		b.add(200);
		b.add(300);
		b.add(400);
		
	
		System.out.println(b);
		System.out.println(a);
		

	}

}
