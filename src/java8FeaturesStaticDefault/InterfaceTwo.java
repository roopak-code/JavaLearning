package java8FeaturesStaticDefault;

public interface InterfaceTwo {
	
	default void m3() {
		System.out.println("This is default method m3 from interface 2....");
	}
	
	default void m4() {
		System.out.println("This is from InterfaceTwo");
	}

}
