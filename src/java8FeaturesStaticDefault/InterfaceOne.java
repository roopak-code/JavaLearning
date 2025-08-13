package java8FeaturesStaticDefault;

public interface InterfaceOne {
	
	// Abstract methods or un-implemented methods
	
	void printNames();
	String getNames();
	
	// default methods
	
	default void m1() {
		System.out.println("This is a default method m1 inside interface one");
	}
	
	default String m2() {
		System.out.println("This is a default method m2 inside interface one");
		return("m2");
	}
	
	default void m4() {
		System.out.println("This is from InterfaceOne");
	}
	
	// Static methods
	
	static void m5() {
		System.out.println("This is a static method m5 from InterfaceOne.....");
	}
	
	static String m6() {
		System.out.println("This is a static method m6 from InterfaceOne.....");
		return"Static Method 2";
	}

	
}