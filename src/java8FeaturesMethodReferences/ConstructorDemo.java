package java8FeaturesMethodReferences;

public class ConstructorDemo {

	public static void main(String[] args) {

		GetEmployeeInstance employee = Employee::new;

		Employee emp = employee.getEmployee(100, "Test");
		
		System.out.println(emp.getId());
		System.out.println(emp.getName());

	}

}
