package day6;

public class TwoDimensionalArray {

	public static void main(String[] args) {
		
		int a[][]=new int[3][2];
		
		a[0][0]=1;
		a[0][1]=2;
		
		a[1][0]=3;
		a[1][1]=4;
		
		a[2][0]=3;
		a[2][1]=4;
		
		
		int b[][]= {{100,200},{300,400}};
		
		System.out.println("No of rows: "+ a.length);
		
		System.out.println("No of Columns "+ a[0].length);
		
		System.out.println(a[0][1]);
		
		for (int x=0; x<a.length; x++) {
			for (int y=0; y<a[x].length;y++) {
				System.out.print(a[x][y]+" ");
			}
			System.out.println();
		}
		
		for (int x[]:b) {
			for(int y:x) {
				System.out.print(y+" ");
			}
			System.out.println();
		}
		

	}

}
