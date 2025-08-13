package day3;

public class TernaryOperation {

	public static void main(String[] args) {

		// var=exp ? result1 : result 2;
		
		int a=100, b=200;
		
		int x=(a<b) ? a:b;
		
		System.out.println(x);
		
		int y=(1==1)?a:b;
		
		System.out.println(y);
		
		int person_age=25;
		
		String eligible = (person_age>=18) ? "Yes, eligible for vote": "No, a Minor";
		
		System.out.println(eligible);

	}

}
