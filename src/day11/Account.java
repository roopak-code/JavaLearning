package day11;

public class Account {
	
	private int acctNo;
	
	private String name;
	
	private double amount;
	
	void setAcctNo(int accountNumber) {
		acctNo=accountNumber;
	}
	
	int getAcctNo() {
		return acctNo;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public double getAmount() {
		return amount;
	}

	public void setAmount(double amount) {
		this.amount = amount;
	}
	
	
	
	
}
