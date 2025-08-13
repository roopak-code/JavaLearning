package predefined;

public class Employee {
	
	private int id;
	private String Name;
	private double salary;
	private String gender;

	@Override
	public boolean equals(Object o) {
		Employee e=(Employee) o;
		return this.getId()==e.getId();
	}
	
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return Name;
	}
	public void setName(String name) {
		Name = name;
	}
	public double getSalary() {
		return salary;
	}
	public void setSalary(double salary) {
		this.salary = salary;
	}
	
	

}
