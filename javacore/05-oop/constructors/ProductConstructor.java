// Demonstrates constructors with a Product Constructor example.
public class ProductConstructor {
    private final String name;
    private final double price;
    ProductConstructor(String name, double price) {
        this.name = name;
        this.price = price;
    }
    public static void main(String[] args) {
        ProductConstructor product = new ProductConstructor("Notebook", 75.50);
        System.out.println(product.name + ": " + product.price);
    }
}
