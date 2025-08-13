package day10;

public class StudentMain {

	public static void main(String[] args) {
		
		// using Constructor
		
		Student st=new Student(3, "XYZ", 'C');
		
		st.printStudData();
		
		// 1. Storing data in variables using object
		
		st.sid=1;
		st.sname="ABC";
		st.grade='A';
		
		st.printStudData();
		
		// using method
		
		st.setStudentData(2, "PQR", 'B');
		
		st.printStudData();
		
				
		
	}

}
