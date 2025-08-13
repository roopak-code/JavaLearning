package typeCasting;

class Animal{}

class Dog extends Animal{}
class Cat extends Animal{}


public class TypeCastExamples {

	public static void main(String[] args) {
		
		Animal a=new Dog();
		
		Cat c=(Cat) a;
		
		Dog dg=new Dog();
		
		//Cat ct=(Cat)dg; invalid as dog don't have relationship with cat
		
		Animal an=new Dog();
		
		Cat ct=(Cat)an;

	}

}

