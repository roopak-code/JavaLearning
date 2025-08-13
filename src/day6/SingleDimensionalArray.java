package day6;

public class SingleDimensionalArray {

	public static void main(String[] args) {
		
		// Declaring an Array
		
		int a[]=new int[5];
		
		a[0]=1;
		a[1]=2;
		a[2]=3;
		a[3]=4;
		a[4]=5;
		
		
		System.out.println(a[3]);
		
		System.out.println(a.length);
		
		int b[]= {100,200,300,400,500};
		
		// Normal For loop 
		for (int i=0;i<b.length; i++) {
			System.out.println(b[i]);
		}
		
		// Enhanced for loop
		for (int i:a) {
			System.out.println(i);
		}

	}

}
