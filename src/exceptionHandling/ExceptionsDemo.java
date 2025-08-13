package exceptionHandling;

import java.util.Scanner;

public class ExceptionsDemo {

	public static void main(String[] args) {

		System.out.println("Program is started......");

		Scanner sc = new Scanner(System.in);
		
		//Example 1:
		System.out.println("Enter a number:");
		int num = sc.nextInt();
		System.out.println(100 / num); // Arithmetic exception if user enters zero

		//Example 2:
		int a[] = new int[5];

		System.out.println("Enter the position(0-4):");
		int pos = sc.nextInt();

		System.out.println("Enter a value:");

		int val = sc.nextInt();

		a[pos] = val; // ArrayIndexOutOfBound Exception if user trying to give index which doesn't
						// exist

		System.out.println(a[pos]);

		//Example 3:
		String c = null;
		System.out.println(c.length()); // Null Pointer Exception

		//Example 4:
		String s = "welcome";
		int b = Integer.parseInt(s); // NumberFormat Exception as user provided incorrect input
		System.out.println(b);

		System.out.println("Program is completed......");

		System.out.println("Program is exited......");

	}

}
