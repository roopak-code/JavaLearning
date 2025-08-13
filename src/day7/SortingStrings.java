package day7;

import java.util.Arrays;

public class SortingStrings {

	public static void main(String[] args) {
		
		char a[]= {'f','b','r','a'};
		
		System.out.println("Before Sorting...." + Arrays.toString(a));
		
		Arrays.sort(a);
		
		System.out.println("After Sorting...." + Arrays.toString(a));
		
	}

}
