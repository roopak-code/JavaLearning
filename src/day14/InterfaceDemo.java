package day14;


interface Shape{
	
	int length=10; // final & static
	int width=20;
	
	default void square() {
		System.out.println("This is a square - default method");
	}
	
	void circle(); // Abstract method
	
	static void rectangle() {
		System.out.println("This is a rectangle - static method");
	}
	
}

public class InterfaceDemo implements Shape {

	public static void main(String[] args) {
		
		//Scenario 1
		InterfaceDemo obj=new InterfaceDemo();
		obj.circle();
		obj.square();
		Shape.rectangle();
		obj.triangle();
		
		//Scenario 2
		Shape obj2=new InterfaceDemo();
		obj2.circle();
		obj2.square();
		
		
	}

	void triangle() {
		System.out.println("This is a triangle");
	}
	
	public void circle() {
		System.out.println("This is a circle - abtract method");
	}

}
