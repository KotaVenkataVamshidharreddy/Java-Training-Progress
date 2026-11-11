// Demonstrates interfaces with a Comparable Product example.
public class ComparableProduct {
    static class Product implements Comparable<Product> {
        private final String name;
        private final double price;
        Product(String name, double price) {
            this.name = name;
            this.price = price;
        }
        @Override
        public int compareTo(Product other) {
            return Double.compare(price, other.price);
        }
    }
    public static void main(String[] args) {
        Product first = new Product("Pen", 10);
        Product second = new Product("Book", 80);
        System.out.println(first.compareTo(second) < 0);
    }
}
