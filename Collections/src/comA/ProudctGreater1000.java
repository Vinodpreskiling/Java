package comA;
import java.util.*;

class Product {
    int id;
    String name;
    double price;

    Product(int id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }
}

public class ProudctGreater1000 {

	public static void main(String[] args) {

List<Product> products = new ArrayList<>();

        products.add(new Product(1, "Laptop", 60000));
        products.add(new Product(2, "Mouse", 500));
        products.add(new Product(3, "Keyboard", 1200));
        products.add(new Product(4, "Headphones", 1500));


products.stream()
.filter(p -> p.price > 1000)
.map(p -> p.id + " " + p.name + " " + p.price)
.forEach(System.out::println);



	}

}
