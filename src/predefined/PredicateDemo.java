package predefined;

import java.util.function.Predicate;

public class PredicateDemo {

	public static void main(String[] args) {

		// Req: age>25

		Predicate<Integer> ageCheck = i -> i > 25;

		System.out.println(ageCheck.test(35));
		System.out.println(ageCheck.test(14));

		if (ageCheck.test(45)) {
			System.out.println("Eligible");
		}

		// Employee Object : find out salary >25000

		Employee e1 = new Employee();

		e1.setId(1);
		e1.setName("Test");
		e1.setSalary(2100);
		e1.setGender("Female");

		Predicate<Employee> empSalaryCheck = emp -> emp.getSalary() > 25000;

		if (empSalaryCheck.test(e1)) { 
			System.out.println("Employee Salary is more than 25000");
		} else {
			System.out.println("Employee Salary is less than 25000");
		}

		Predicate<Employee> maleCheck = emp -> emp.getGender().equalsIgnoreCase("male");

		boolean resultAnd = empSalaryCheck.and(maleCheck).test(e1);

		System.out.println(resultAnd);

		boolean resultOr = empSalaryCheck.or(maleCheck).test(e1);

		System.out.println(resultOr);

		boolean resultNegate = maleCheck.negate().test(e1);

		System.out.println(resultNegate);

		Predicate<Employee> baseEmp = Predicate.isEqual(e1);

		Employee e2 = new Employee();

		e2.setId(1);
		e2.setName("Test");
		e2.setSalary(21000);
		e2.setGender("Male");

		boolean result = baseEmp.test(e2);
		System.out.println(result);

	}

}
