package day8;

public class StringMethods {

	public static void main(String[] args) {
		
		String s="welcome";
		
		System.out.println(s.length()); // gives the length of a String(Number of characters)
		
		// concat()- join Strings
		
		String s1="welcome";
		String s2=" to java";
		
		System.out.println(s1.concat(s2));
		
		// trim()- remove spaces right and left side
		
		s="   welcome  ";
		
		System.out.println(s.length());
		
		System.out.println(s.trim());
		System.out.println(s.trim().length());
		
		
		// charAt() - returns a character from a string based on index
		
		System.out.println(s.charAt(6));
		
		//contains()- checks if provided string is present in original string - returns true/false
		
		
		System.out.println(s1.contains(s2));
		
		System.out.println(s.contains(s1));
		
		// equals(), equalsIgnoreCase() - Compares String
		
		
		String s3="Hello";
		String s4="hello";
		
		System.out.println(s3.equals(s4));
		System.out.println(s3.equalsIgnoreCase(s4));
		
		// replace() - replace single/multiple characters in a string
		
		String s5="Welcome to Selenium Java Selenium";
		
		System.out.println(s5.replace('e','x'));
		
		System.out.println(s5.replace("Selenium", "Playright"));
		
		// subString() - can extract some portion of the string
		
		System.out.println(s.substring(0, 6));
		
		System.out.println(s4.substring(2));
		
		// toUpperCase(), toLowerCase()
		
		System.out.println();
		
		System.out.println(s4.toUpperCase());
		
		System.out.println(s4.toLowerCase());
		
		// split() - splits the string in multiple parts based on delimeter
		
		String e="abc@gmail.com";
		
		String a[]=e.split("@");
		
		System.out.println(a[0]);
		System.out.println(a[1]);
		
		String amount="$15,26,004";
		
		System.out.println(amount.replace("$","").replaceAll(",",""));
		
		

	}

}
