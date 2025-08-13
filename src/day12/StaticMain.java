package day12;

public class StaticMain {

	public static void main(String[] args) {

		StaticDemo.m1();
		System.out.println(StaticDemo.a);

		StaticDemo sd = new StaticDemo();

		System.out.println(sd.b);
		sd.m2();
	}

}
