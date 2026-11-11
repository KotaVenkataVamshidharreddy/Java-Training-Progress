// Demonstrates final with a Final Parameter Demo example.
public class FinalParameterDemo {
    static int addTax(final int price) {
        return price + price * 18 / 100;
    }
    public static void main(String[] args) {
        System.out.println(addTax(1000));
    }
}
