public class OverrideToString {
    static class Product {
        private final String name;

        Product(String name) {
            this.name = name;
        }

        @Override
        public String toString() {
            return "Product{name='" + name + "'}";
        }
    }

    public static void main(String[] args) {
        Product product = new Product("Keyboard");
        System.out.println(product);
    }
}
