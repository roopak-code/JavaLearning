package day7;

public class SearchingElementInArray {

	public static void main(String[] args) {
		
		int a[]= {100,200,300,400,500};
		
		int search_element=300;
		
		boolean status=false;
		
		for (int x:a) {
			if(x==search_element) {
				System.out.println("Element Found");
				status=true;
				break;
			}
		}
		if (status==false) {
		System.out.println("Element Not Found");
		}

	}

}
