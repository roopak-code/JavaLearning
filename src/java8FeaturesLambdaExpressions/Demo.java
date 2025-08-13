package java8FeaturesLambdaExpressions;

public class Demo {

	public static void main(String[] args) {
		
		// Interface can refer implementation of class
		Calculate calc=new Camel();
		
		calc.printName();
		
		// Lambda Expression implementation
		
		Calculate abc=() ->{
			System.out.println("This is ABC Company");
		};
		
		Calculate xyz=() ->{
			System.out.println("This is XYZ Company");
		};
		
		abc.printName();
		xyz.printName();


	}

}
