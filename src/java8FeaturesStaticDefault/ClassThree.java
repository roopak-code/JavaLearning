package java8FeaturesStaticDefault;

public class ClassThree implements InterfaceOne,InterfaceTwo{

	@Override
	public void printNames() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public String getNames() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void m4() {
		// TODO Auto-generated method stub
		InterfaceTwo.super.m4();
		InterfaceOne.super.m4();
	}
	
	

}
