package exceptionHandling;

public class MultipleCatchBlocks {

	public static void main(String[] args) {
		
		System.out.println("Program is started......");
		
		
		String s=null;
		
		try {
		System.out.println(s.length());
		}
		catch(ArithmeticException a) {
			System.out.println(a.getMessage());
		}
		catch(NullPointerException n)
		{
			System.out.println("Handled Excpetion");
			System.out.println(n.getMessage());
		}
		
		System.out.println("Program is completed......");

	}

}
