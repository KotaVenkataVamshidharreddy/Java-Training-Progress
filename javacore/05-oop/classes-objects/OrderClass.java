// Demonstrates classes objects with a Order Class example.
public class OrderClass {
    private final int orderNumber;
    private final double total;
    OrderClass(int orderNumber, double total) {
        this.orderNumber = orderNumber;
        this.total = total;
    }
    void printReceipt() {
        System.out.println("Order " + orderNumber + ": " + total);
    }
    public static void main(String[] args) {
        new OrderClass(104, 1299.50).printReceipt();
    }
}
