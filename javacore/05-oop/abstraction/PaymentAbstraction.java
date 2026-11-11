public class PaymentAbstraction {
    interface PaymentMethod {
        void pay(double amount);
    }

    static class CardPayment implements PaymentMethod {
        public void pay(double amount) {
            System.out.println("Paid by card: " + amount);
        }
    }

    static void checkout(PaymentMethod method, double amount) {
        method.pay(amount);
    }

    public static void main(String[] args) {
        checkout(new CardPayment(), 1250);
    }
}
