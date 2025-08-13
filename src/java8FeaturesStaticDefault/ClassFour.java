package java8FeaturesStaticDefault;

public class ClassFour implements InterfaceOne{

	@Override
	public void printNames() {
		InterfaceOne.m5();
		System.out.println("Printing the names");
		
	}

	@Override
	public String getNames() {
		System.out.println("Getting the names");
		return "Implementation of abstract Method";
	}
	
	
	
	
	

}
