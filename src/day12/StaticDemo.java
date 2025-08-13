package day12;

public class StaticDemo {

	static int a=10;
	int b=20;
	
	static void m1() {
		System.out.println("This is a m1 static method....");
	}
	
	void m2() {
		System.out.println("This is non static m2 method....");
	}
	
	
	public static void main(String[] args) {
		
		System.out.println(a);
		m1();
		 
		StaticDemo sd=new StaticDemo();
		
		System.out.println(sd.b);
		
		sd.m2();
		sd.m();

	}
	
	void m() {
		System.out.println(a);
		System.out.println(b);
		m1();
		m2();
	}

}
