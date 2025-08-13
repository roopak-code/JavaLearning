package day9;

public class StringComparision {

	public static void main(String[] args) {

		String s1 = "welcome";
		String s2 = "welcome";

		System.out.println(s1 == s2); // true
		System.out.println(s1.equals(s2)); // true

		String s3 = new String("hello");
		String s4 = new String("hello");

		System.out.println(s3.equals(s4)); // true

		System.out.println(s3 == s4); // false

		String s5 = "abc";
		String s6 = new String("abc");

		System.out.println(s5 == s6); // false
		System.out.println(s5.equals(s6)); // true

		String s7 = "abc";
		String s8 = new String("abc");

		String s9 = s8;

		System.out.println(s7 == s8); // compares objects and returns false
		System.out.println(s7.equals(s8)); // compares values and returns true

		System.out.println(s8 == s9);// true because objects are same

		System.out.println(s8.equals(s9));

		System.out.println(s7 == s9);

		System.out.println(s7.equals(s9));

	}

}
