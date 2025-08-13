package java8Streams;

import java.util.ArrayList;
import java.util.List;

class Product {
	int id;
	String name;
	double price;

	public Product(int id, String name, double price) {
		this.id = id;
		this.name = name;
		this.price = price;
	}

}

public class FilterDemo4 {

	public static void main(String[] args) {

		List<Product> productsList = new ArrayList<Product>();

		productsList.add(new Product(1, "HP", 23000));
		productsList.add(new Product(2, "Dell", 25000));
		productsList.add(new Product(3, "Leneovo", 18000));
		productsList.add(new Product(4, "Sony", 55000));
		productsList.add(new Product(5, "Apple", 95000));

		productsList.stream()
							.filter(p -> p.price > 23000)
							.forEach(pr ->System.out.println(pr.price));

	}

}
