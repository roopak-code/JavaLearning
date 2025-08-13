package day15;

public class Test2 {

	public static void main(String[] args) {
		
		Test1 t=new Test1();
		
		System.out.println(t.x); // here x has default access modifier
		
		// t.y cannot be accessible as y is private

	}

}
