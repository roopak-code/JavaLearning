package day5;

public class WhileLoops {

	public static void main(String[] args) {

		int i = 1;
		

		while (i <= 10) {
			System.out.println(i);
			i++;
		}

		int x = 1;

		while (x <= 10) {
			if (x % 2 == 0) {
				System.out.println(x + " is a even number");
			} else {
				System.out.println(x + " is a odd number");
			}
			x++;
		}
		
		i=1;

		do {
			System.out.println(i);
			i++;
		} while (i <= 10);
		
		int a=5;
		while (true) {
			System.out.println("Hello");
			a++;
			if (a==10) {
				break;
			}
		}
	}

}

