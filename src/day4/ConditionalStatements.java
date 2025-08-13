package day4;

public class ConditionalStatements {

	public static void main(String[] args) {

		int person_age = 25;

		if (person_age >= 18) {
			System.out.println("Person is eligible to vote");
		}

		person_age = 10;

		if (person_age >= 18) {
			System.out.println("Person is eligible to vote");
		} else {
			System.out.println("Person is not eligible to vote");
		}
		
		int num=26;
		
		if(num%2==0) {
			System.out.println("It's a Even Number");			
		}else {
			System.out.println("Its a Odd Number");
		}
		
		int number=-9;
		
		if(number>0) {
			System.out.println("Its a positive number");
		}else if(number<0) {
			System.out.println("Its a negative number");
		}else {
			System.out.println("Its a Zero");
		}

		int a=1000,b=5000,c=250;
		
		if (a>b && a>c) {
			System.out.println("a is largest");
		}else if(b>a && b>c) {
			System.out.println("b is largest");
		}else {
			System.out.println("c is largest");
		}
		
		if(true) {
			if(true) {
				System.out.println("abc");
			}else {
				System.out.println("xyz");
			}
		}else {
			System.out.println("123");
		}
	}
}
