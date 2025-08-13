package day9;

public class ReverseString {

	public static void main(String[] args) {

		// Using String built in methods
		String s = "welcome";

		String rev = "";

		for (int i = s.length() - 1; i >= 0; i--) {

			rev = rev + s.charAt(i);

		}
		System.out.println("Reverse String is: " + rev);
		
		// using character Array
		String r="selenium";
		
		String p="";
		
		char a[]=r.toCharArray();
		
		for (int i=a.length-1; i>=0; i--) {
			
			p=p+(a[i]);
		}
		System.out.println("Reverse String is: " + p);
		
		// String Buffer
		StringBuffer b=new StringBuffer("welcome");
		
		System.out.println(b);
		
		System.out.println("Reverse String is: " + b.reverse());
		
		// String Builder
		StringBuilder c=new StringBuilder("selenium");
				
		System.out.println("Reverse String is: " + c.reverse());
		
	}

}
