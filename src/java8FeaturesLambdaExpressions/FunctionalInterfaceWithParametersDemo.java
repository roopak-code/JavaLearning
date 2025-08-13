package java8FeaturesLambdaExpressions;

public class FunctionalInterfaceWithParametersDemo {

	public static void main(String[] args) {
		
		// 1st Lambda expression
		CalcOperation addition =(int x, int y) -> {
			System.out.println("Values are : "+x+","+y);
			return x+y;
		};
		
		// Executing lambda expression implementation....
		double result=addition.operation(10, 20);
		
		System.out.println(result);
		
		// 2nd Lambda expression
		CalcOperation subtraction= (p,q) -> {
			System.out.println("Values are : "+p+","+q);
			return p-q;
		};
		
		result=subtraction.operation(100,50);
		System.out.println(result);
		
		// 3rd Lambda expression
		CalcOperation multiplication =(p,q) -> p*q;
		
		System.out.println(multiplication.operation(2, 3));
		
		// Executing the default methods
		multiplication.toString();
		
		// Executing Static methods
		
		CalcOperation.typeOfOperations();
	}

}
