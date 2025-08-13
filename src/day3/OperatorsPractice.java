package day3;

public class OperatorsPractice {

	public static void main(String[] args) {
		
		int a=100;
		int b=50;
		
		// Arithmetic Operators +,-,*,/,%
		
		System.out.println("The addition of a & b is: " + (a+b));
		System.out.println("The subtraction of a & b is: " + (a-b));
		System.out.println("The multiplication of a & b is: " + (a*b));
		System.out.println("The Division(Quotient) of a & b is: " + (a/b));
		System.out.println("The Modular Division (Remainder) of a & b is: " + (a%b));
		
		// Relational or Comparison Operators <,<=,>,>=,==,!= And these always return boolean values true or false
		
		System.out.println(a<b);
		System.out.println(a<=b);
		System.out.println(a>b);
		System.out.println(a>=b);
		System.out.println(a==b);
		System.out.println(a!=b);
		
		// Logical Operators &&, ||, !  And these always return boolean value true or false. Works between boolean variables
		
		boolean x=true;
		boolean y=false;
		
		System.out.println(x&&y);
		System.out.println(x||y);
		System.out.println(!x);
		System.out.println(!y);
		
		

	}

}
