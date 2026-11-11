public class PaymentInterface {
    interface PaymentMethod {
        void pay(double amount);
    }

    static class CashPayment implements PaymentMethod {
        public void pay(double amount) {
            System.out.println("Cash payment: " + amount);
        }
    }

    public static void main(String[] args) {
        PaymentMethod method = new CashPayment();
        method.pay(200);
    }
}
