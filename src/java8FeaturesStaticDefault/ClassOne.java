package java8FeaturesStaticDefault;

public class ClassOne implements InterfaceOne{

	@Override
	public void printNames() {
		System.out.println("Printing the names");
		
	}

	@Override
	public String getNames() {
		
		m1(); // Calling default methods directly inside a class implemented method
		
		System.out.println("Getting the names");
		return "Implementation of abstract Method";
	}
	
	public void m1() {
		System.out.println("This is a default method m1 from interfaceOne overridden in ClassOne");
	}
	
	

}
