package day15;

public class DataConversion {

	public static void main(String[] args) {
		
		// String --> int
		
		// String s="welcome"; cannot convert to int
		
		String s1="1562";
		String s2="152";
		
		System.out.println(s1+s2);
		
		System.out.println(Integer.parseInt(s2)+Integer.parseInt(s1));
		
		// String --> double
		String s3="1.25";
		String s4="6.58";
		
		System.out.println(Double.parseDouble(s4)+Double.parseDouble(s3));
		
		// String -- > boolean
		String s5="welcome";
		String s6="true";
		
		System.out.println(Boolean.parseBoolean(s6));
		System.out.println(Boolean.parseBoolean(s5));
		
		// String --> char is not possible
		
		// int, double, boolean, char --> String
		
		int a=10;
		double b=2.68;
		boolean c=true;
		char d='R';
		
		System.out.println(String.valueOf(a));
		System.out.println(String.valueOf(b));
		System.out.println(String.valueOf(c));
		System.out.println(String.valueOf(d));
	}

}
