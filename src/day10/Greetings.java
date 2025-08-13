package day10;

public class Greetings {
	
	// No Parameters & no return value
	
	void m1() {
		System.out.println("Hello");
	}
	
	// No Parameters Return Value
	
	String m2() {
		return ("Hello! How are you??");
	}
	
	// Takes Parameters No Return Value
	
	void m3(String name){
		System.out.println("Hello "+ name);
	}
	
	// Takes Parameters Returns Value
	
	String m4(String name) {
		return  ("Hello "+name);
	}

}
