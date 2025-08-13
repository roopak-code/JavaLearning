package java8FeaturesMethodReferences;

import java.util.Arrays;

public class MethodReferences {

	public static void main(String[] args) {
		
		// Static Methods : Class Named
		EmployeeValidation validEmployee = Employee :: validateEmpDetails;
		
		
		// Validation Employee Details
		
		Employee emp1=new Employee();
		
		
		System.out.println(validEmployee.isValidEmployee(emp1));
		
		Employee emp2=new Employee();
		emp2.setId(1);
		emp2.setName("test");
		
		System.out.println(validEmployee.isValidEmployee(emp2));
		
		String[] values= {"hfd", "bfh","jhg"};
		
//		Arrays.sort(values, (o1,o2) -> o1.compareToIgnoreCase(o2));
		
		Arrays.sort(values, String :: compareToIgnoreCase);
		
		for (String str:values) {
			System.out.println(str);
		}
		
	}

}
