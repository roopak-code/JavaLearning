package day13;


	
	class A{
		int a=100;
		void display() {
			System.out.println(a);
		}
	}
	
	class B extends A{
		int b=200;
		void show() {
			System.out.println(b);
		}
		
	}
	
	class C extends B{
		int c=300;
		
		void print() {
			System.out.println(c);
		}
	}
	
	public class InheritanceTypes {

	public static void main(String[] args) {
		
		B objb = new B();
		
		System.out.println(objb.a);
		System.out.println(objb.b);
		
		objb.display();
		objb.show();
		
		C objc=new C();
		
		objc.display();
		objc.show();
		objc.print();
		
		System.out.println(objc.a);
		System.out.println(objc.b);
		System.out.println(objc.c);
		
	}

}
