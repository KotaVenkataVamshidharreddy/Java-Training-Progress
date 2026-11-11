public class PaymentDispatch {
    static class Payment {
        void pay(double amount) {
            System.out.println("Generic payment: " + amount);
        }
    }

    static class CardPayment extends Payment {
        @Override
        void pay(double amount) {
            System.out.println("Card payment: " + amount);
        }
    }

    public static void main(String[] args) {
        Payment payment = new CardPayment();
        payment.pay(350);
    }
}
