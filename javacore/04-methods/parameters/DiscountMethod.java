public class DiscountMethod {
    static double applyDiscount(double price, double discountPercent) {
        double discount = price * discountPercent / 100;
        return price - discount;
    }
    public static void main(String[] args) {
        double finalPrice = applyDiscount(1250, 15);
        System.out.printf("Final price: %.2f%n", finalPrice);
    }
}
