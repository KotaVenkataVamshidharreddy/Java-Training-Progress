import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class SortableItems {
    static class Product implements Comparable<Product> {
        private final String name;
        private final double price;

        Product(String name, double price) {
            this.name = name;
            this.price = price;
        }

        public int compareTo(Product other) {
            return Double.compare(price, other.price);
        }

        public String toString() {
            return name + ": " + price;
        }
    }

    public static void main(String[] args) {
        List<Product> products = new ArrayList<>();
        products.add(new Product("Book", 250));
        products.add(new Product("Pen", 15));
        Collections.sort(products);
        System.out.println(products);
    }
}
