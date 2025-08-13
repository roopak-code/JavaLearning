package day10;

public class EmployeeMain {
	
public static void main(String[] args) {
		
		Employee emp1=new Employee(); // Object of class
		
		emp1.eid=101;
		emp1.ename="ABC";
		emp1.job="Testing";
		emp1.sal=12000;
		
		emp1.display();
		
		Employee emp2=new Employee();
		
		emp2.eid=102;
		emp2.ename="PQR";
		emp2.job="Developer";
		emp2.sal=15000;
		
		emp2.display();

	}


}
