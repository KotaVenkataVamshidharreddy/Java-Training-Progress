// Q3: Calculate subtotal, discount, tax, and final bill.
public class ShoppingBill {
    public static void main(String[] args) {
        double price = 799.0, quantity = 3, discountRate = 0.10, taxRate = 0.05;
        double subtotal = price * quantity;
        double discount = subtotal * discountRate;
        double taxable = subtotal - discount;
        System.out.printf("Subtotal: %.2f%nDiscount: %.2f%nTotal: %.2f%n", subtotal, discount, taxable * (1 + taxRate));
    }
}
