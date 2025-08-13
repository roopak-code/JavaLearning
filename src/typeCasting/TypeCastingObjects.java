package typeCasting;

class Parent{
	
	String name="john";
	
	void m1() {
		System.out.println("This is m1 from parent.....");
	}
	
}

class Child extends Parent{
	int id=101;
	void m2() {
		System.out.println("this is m2 from child....");
	}
}


public class TypeCastingObjects {

	public static void main(String[] args) {
		
		Child c=new Child();
		
		System.out.println(c.name);
		c.m1();
		System.out.println(c.id);
		c.m2();
		
		Parent p=new Child(); // UpCasting
		
		System.out.println(p.name);
		p.m1();
		
		/*
		 * Parent p1=new Parent(); Child c1=(Child)p1;
		 * 
		 * System.out.println(c1.name); c1.m1(); System.out.println(c1.id); c1.m2();
		 */
		

	}

}
