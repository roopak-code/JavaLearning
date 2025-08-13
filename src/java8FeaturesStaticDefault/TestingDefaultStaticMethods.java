package java8FeaturesStaticDefault;

public class TestingDefaultStaticMethods {

	public static void main(String[] args) {
		
		ClassOne obj=new ClassOne();
		
		// Calling Abstract Methods from ClassOne
		obj.printNames();
		obj.getNames();
		
		// Calling default methods from ClassOne
		obj.m1();
		String s=obj.m2();
		System.out.println(s);
		
		System.out.println("------------------");
		
		ClassTwo obj2=new ClassTwo();
		
		// Calling Abstract Methods from ClassTwo
		obj2.printNames();
		obj2.getNames();
		
		// Calling default methods from ClassTwo
		obj2.m1();
		obj2.m2();
		
		System.out.println("------------------");
		ClassThree obj3=new ClassThree();
		
		// Default methods from InterfaceOne
		obj3.m1();
		obj3.m2();
		
		// Default methods from InterfaceTwo
		obj3.m3();
		
		obj3.m4();
		
		System.out.println("------------------");
		// Accessing static methods using classFour Instance
		
		ClassFour obj4=new ClassFour();
		
		InterfaceOne.m5();
		InterfaceOne.m6();
		

	}

}
