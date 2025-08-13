package exceptionHandling;

public class FinallyBlock {

	public static void main(String[] args) {
		
System.out.println("Program is started......");
		
		
		String s=null;
		
		try {
		System.out.println(s.length());
		}
		catch(Exception a) {
			System.out.println(a.getMessage());
		}
		finally
		{
			System.out.println("Code in finally block ");
		}
		
		System.out.println("Program is completed......");
	}

}
