// Q2: Call overridden methods through a base-class reference.
class Payment {
    void pay(double amount) {
        System.out.println("Paying " + amount);
    }
}
class CardPayment extends Payment {
    @Override void pay(double amount) {
        System.out.println("Card payment: " + amount);
    }
}
public class RuntimePolymorphism {
    public static void main(String[] args) {
        Payment payment = new CardPayment();
        payment.pay(250.0);
    }
}
