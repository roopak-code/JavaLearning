package exceptionHandling;

import java.util.Scanner;

public class HandleExceptions {

	public static void main(String[] args) {
		
		System.out.println("Program is started......");

		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter a number:");
		int num = sc.nextInt();
		
		try {
		System.out.println(100 / num); // Arithmetic exception if user enters zero
		}
		catch(ArithmeticException a) {
			System.out.println("Example for Arithmetic Exception....User enetered invalid number");
		}

		System.out.println("Program is completed......");

		System.out.println("Program is exited......");

	}

}
