package typeCasting;

public class TypeCastingDemo {
	
	// Upcasting - converting from smaller to larger - int -->long
	
	// Downcasting  -converting from larger to smaller - float --> double

	public static void main(String[] args) {
		
		int intValue=100;
		
		long longValue=intValue;
		
		System.out.println(longValue);
		
		float floatValue=10.5f;
		
		double doubleValue=floatValue;
		
		System.out.println(doubleValue);
		
		long a=156238;
		
		int b=(int)a;
		System.out.println(b);
		
		double c=25.63;
		
		float d=(float) c;
		
		System.out.println(d);

	}

}
