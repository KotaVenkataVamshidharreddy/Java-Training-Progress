// Demonstrates final with a Final Variable Demo example.
public class FinalVariableDemo {
    private static final double TAX_RATE = 0.18;
    public static void main(String[] args) {
        double price = 500;
        System.out.println("Tax: " + price * TAX_RATE);
    }
}
