package day9;

public class StringVsStringBuilderVsStringBuffer {

	public static void main(String[] args) {

		String s = new String("welcome");

		System.out.println(s);

		s.concat("to java");

		System.out.println(s);

		StringBuffer p = new StringBuffer("Welcome");

		p.append(" to Java");

		System.out.println(p);

		StringBuilder q = new StringBuilder("Welcome");

		q.append(" to Java");

		System.out.println(q);

	}

}
