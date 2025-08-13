package day11;

public class AcountMain {

	public static void main(String[] args) {

		Account acc = new Account();

		acc.setAcctNo(1456);

		System.out.println(acc.getAcctNo());
		
		acc.setName("ABC");
		
		System.out.println(acc.getName());
		
		acc.setAmount(156.35);
		
		System.out.println(acc.getAmount());
				

	}

}
