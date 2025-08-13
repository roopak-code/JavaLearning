package day13;

class Test1 {
	void m1() {
		System.out.println("This is m1 method for Test1....");
	}

	final void m2() {
		System.out.println("This is m2 method for Test1....");
	}
}

class Test2 extends Test1 {
	void m1() {
		System.out.println("This is m1 method overridden in Test2");
	}

	/* Final Method cannot be overridden
	 * void m2() {
	 * 
	 * }
	 */
}

final class Test3{
	void m3() {
		System.out.println("This is m3 method for Test3....");
	}
}

/* Final Class cannot be extended by sub classes
 * class Test4 extends Test3{
 * 
 * }
 */

public class FinalMethodKeyword {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
