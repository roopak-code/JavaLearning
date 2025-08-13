package java8FeaturesMethodReferences;

public class MethodReferenceDemo {

	public static void main(String[] args) {
	
		// Lambda Expression of abstract method
		ConvertToUpperCase toUpper=(value) ->{
			System.out.println("In Lambda : connverting value to uppercase");
			return value.toUpperCase();
		};
		
		System.out.println(toUpper.convertToUppercase("abc"));
		
		// Method References
		// Re-using or executing a pre-defined method from String class
		// assigning that method of class
		
		ConvertToUpperCase upperCase= String :: toUpperCase;
		
		System.out.println(upperCase.convertToUppercase("afgh"));

	}

}
