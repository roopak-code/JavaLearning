package java8FeaturesMethodReferences;

public class Employee {

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getGender() {
		return Gender;
	}

	public void setGender(String gender) {
		Gender = gender;
	}

	public double getSalary() {
		return salary;
	}

	public void setSalary(double salary) {
		this.salary = salary;
	}

	private int id;	
	private String name;
	private String Gender;
	private double salary;
	
	Employee(){
		System.out.println("This is Employee Construction with no data");
	}
	
	Employee(int eid, String name){
		System.out.println("This is Employee Construction with data");
		this.id=eid;
		this.name=name;
	}

	// static method
	static boolean validateEmpDetails(Employee employee) {

		if (employee.getId() != 0 && employee.getName() != null) 
			return true;
		return false;
	}

}
