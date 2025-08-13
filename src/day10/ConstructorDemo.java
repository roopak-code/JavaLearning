package day10;

public class ConstructorDemo {

	int x,y;
	
	ConstructorDemo(){
		x=100;
		y=200;
	}
	
	ConstructorDemo(int a, int b){
		x=a;
		y=b;
	}
	
	void sum() {
		System.out.println(x+y);
	}
	
	
	public static void main(String[] args) {
		
		ConstructorDemo obj1=new ConstructorDemo(); // Default Constructor
		obj1.sum(); 
		
		ConstructorDemo obj2=new ConstructorDemo(1,2); // Parameterized Constructor
		obj2.sum(); 
	}

}
