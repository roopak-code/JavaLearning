package java8FeaturesStaticDefault;

public class ClassTwo implements InterfaceOne{

	@Override
	public void printNames() {
		
		System.out.println("In ClassTwo ---Print Names ");
		
	}

	@Override
	public String getNames() {
		System.out.println("In ClassTwo ---Get Names ");
		return "ClassTwo";
	}

}
