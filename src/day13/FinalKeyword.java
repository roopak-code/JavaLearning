package day13;

class Test{
	int x=100;
	final int y=5;
}

public class FinalKeyword {

	public static void main(String[] args) {
		
		Test t=new Test();
		t.x=200;
		System.out.println(t.x);
		//t.y=600; "Final Variable cannot be changed
	}

}
