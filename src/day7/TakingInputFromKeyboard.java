package day7;

import java.util.Arrays;
import java.util.Scanner;

import javax.swing.plaf.synth.SynthOptionPaneUI;

public class TakingInputFromKeyboard {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Please Enter an integer number: ");
		
		int num=sc.nextInt();
		
		System.out.println(num+8);
		
		System.out.println("Please Enter an integer number 1: ");
		int a=sc.nextInt();
		System.out.println("Please Enter an integer number 2: ");
		int b=sc.nextInt();
		
		System.out.println("Addition of 2 number is :" + (a+b));
		
		int x[]=new int[5];
		
		for (int i=0; i<x.length; i++) {
			System.out.println("Enter a value for a poition "+i+" :");
			x[i]=sc.nextInt();
		}
		
		System.out.println("Printing array elements......");
		
		System.out.println(Arrays.toString(x));
		
		
	}

}
