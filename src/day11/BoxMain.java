package day11;

public class BoxMain {

	public static void main(String[] args) {

		Box obj1 = new Box();

		double v1 = obj1.volume();
		System.out.println(v1);
		
		Box obj2 = new Box(105,15.6,5.3);
		
		System.out.println(obj2.volume());
		
		Box obj3 = new Box(2.6);
		
		System.out.println(obj3.volume());

		
	}

}
