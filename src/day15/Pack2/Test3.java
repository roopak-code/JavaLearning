package day15.Pack2;

import day15.Test1;

public class Test3 extends Test1{

	public static void main(String[] args) {
		
		Test3 t=new Test3();
		
		System.out.println(t.z);
		t.m2();
		
		//t.x & t.m1() are not accessible as they have default access modifier
		

	}

}
