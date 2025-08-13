package day5;

public class ForLoops {

	public static void main(String[] args) {
		
		for (int i=1; i<=10; i++) {
			System.out.print(i);
		}
		
		for (int x=2; x<=10; x+=2) {
			System.out.println(x);
		}
		
		for (int y=1; y<=10; y++) {
			if (y%2==0) {
				System.out.println(y + " is a even number");
			}else {
				System.out.println(y + " is a odd number");
			}
		}

	}

}
