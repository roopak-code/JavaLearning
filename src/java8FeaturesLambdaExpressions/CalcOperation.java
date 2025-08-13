package java8FeaturesLambdaExpressions;


@FunctionalInterface
public interface CalcOperation {

	double operation(int a, int b);
	
	default void printInfo() {
		System.out.println("This is default data");
	}
	
	static void typeOfOperations() {
		System.out.println("Static Content : Arithmetic Operations");
	}
}
