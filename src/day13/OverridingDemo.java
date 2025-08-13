package day13;


class Bank{
	double roi() {
		return 0;
	}
}

class Icici extends Bank{
	
	double roi() {
		return 10.5;
	}
	
}

class Sbi extends Bank{
	
	double roi() {
		return 11.5;
	}
}

public class OverridingDemo {

	public static void main(String[] args) {
		
		Icici ic=new Icici();
		
		System.out.println(ic.roi());
		
		Sbi sb=new Sbi();
		
		System.out.println(sb.roi());
		
		Bank bk=new Bank();
		System.out.println(bk.roi());

	}

}
