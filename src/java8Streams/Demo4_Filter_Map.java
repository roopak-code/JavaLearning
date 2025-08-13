package java8Streams;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

class Employee {

	int empid;
	String empName;
	int salary;

	public Employee(int empid, String empName, int salary) {
		this.empid = empid;
		this.empName = empName;
		this.salary = salary;
	}
}

public class Demo4_Filter_Map {

	public static void main(String[] args) {

		List<Employee> employeesList = Arrays.asList(
				new Employee(101, "Alex", 10000),
				new Employee(102, "Brian", 20000),
				new Employee(103, "Charles", 30000),
				new Employee(104, "David", 40000),
				new Employee(105, "Edward", 50000));
		
		List<Integer> empSalaryList=employeesList.stream().filter(emp -> emp.salary>20000).map(emp -> emp.salary).collect(Collectors.toList());
		
		System.out.println(empSalaryList);

	}

}
