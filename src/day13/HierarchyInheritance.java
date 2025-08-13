package day13;


class Parent{
	
	void display(int a) {
		System.out.println(a);
	}
}

class Child1 extends Parent{
	void show(int b) {
		System.out.println(b);
	}
}

class Child2 extends Parent{
	void print(int c) {
		System.out.println(c);
	}
}

public class HierarchyInheritance {

	public static void main(String[] args) {
		
		Child1 c1obj=new Child1();
		c1obj.display(10);
		c1obj.show(20);
		
		Child2 c2obj=new Child2();
		c2obj.display(20);
		c2obj.print(30);

	}

}
