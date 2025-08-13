package day9;

import java.util.Arrays;

public class MutableVsImmutable {

	public static void main(String[] args) {
		
		int a[]= {10,90,20,30,40};
		
		System.out.println(Arrays.toString(a));
		Arrays.sort(a); // Mutable - can change
		System.out.println(Arrays.toString(a));
		
		String s=new String("welcome");
		
		System.out.println(s);
	
		s.concat("to java");
		
		System.out.println(s);
	}

}
