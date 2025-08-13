package day13;


class Abc{
	
	void m1(int a) {
		System.out.println(a);
	}
	
	void m2(int b) {
		System.out.println(b);
	}
}

class Xyz extends Abc{
	
	//Overriding
	void m1(int a) {
		System.out.println(a*a);
	}
	
	//Overloading
	void m2(int a, int b) {
		System.out.println(a+b);
	}
}

public class OverridingVsOverloading {

	public static void main(String[] args) {
		
		Xyz obj1=new Xyz();
		
		obj1.m1(20);
		obj1.m2(10);
		obj1.m2(5,5);
	}

}
