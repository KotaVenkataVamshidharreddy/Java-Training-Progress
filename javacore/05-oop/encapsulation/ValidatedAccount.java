public class ValidatedAccount {
    private double balance;

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit must be positive.");
        }
        balance += amount;
    }

    public static void main(String[] args) {
        ValidatedAccount account = new ValidatedAccount();
        account.deposit(250);
        System.out.println(account.getBalance());
    }
}
