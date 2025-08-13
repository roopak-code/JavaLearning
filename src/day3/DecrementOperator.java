package day3;

public class DecrementOperator {

	public static void main(String[] args) {
		
		int a=10;
		
		a--; //a=a-1;
		
		System.out.println(a);
		
		int b=9;
		
		int res=b--; // Post Decrement
		
		System.out.println(res);
		System.out.println(b);
		
		int c=8;
		
		int d=--c; // Pre Decrement
		
		System.out.println(d);
		System.out.println(c);
	}
	
}

