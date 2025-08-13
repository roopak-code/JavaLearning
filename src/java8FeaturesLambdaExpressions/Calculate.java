package java8FeaturesLambdaExpressions;

@FunctionalInterface
public interface Calculate {
	
	// Only one abstract methods
	void printName();
	
	// N number of default methods
	
	default void m1() {
		System.out.println("This is default method m1");
	}
	
	default void m2() {
		System.out.println("This is default method m2");
	}
	
	// N number of static methods
	
	static void m3() {
		System.out.println("This is static method m3");
	}
	
	static void m4() {
		System.out.println("This is static method m4");
	}


}
