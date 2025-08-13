package day10;

public class GreetingsMain {

	public static void main(String[] args) {
		
		Greetings obj1= new Greetings();
		
		obj1.m1();
		
		String s=obj1.m2();
		System.out.println(s);
		
		obj1.m3("ABC");
		
		String s1= obj1.m4("PQR");
		
		System.out.println(s1);

	}

}
