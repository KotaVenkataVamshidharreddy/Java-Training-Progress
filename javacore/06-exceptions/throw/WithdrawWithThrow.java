// Q2: Withdraw With Throw practice for throw.
public class WithdrawWithThrow {
    public static void main(String[] args) {
        double balance = 300, amount = 450;
        if (amount > balance) throw new IllegalStateException("Insufficient funds");
    }
}
