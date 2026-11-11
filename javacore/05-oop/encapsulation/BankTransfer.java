public class BankTransfer {
    private final String accountHolder;
    private double balance;

    public BankTransfer(String accountHolder, double openingBalance) {
        this.accountHolder = accountHolder;
        this.balance = openingBalance;
    }

    public boolean transferTo(BankTransfer receiver, double amount) {
        if (amount <= 0 || amount > balance) {
            return false;
        }
        balance -= amount;
        receiver.balance += amount;
        return true;
    }

    public double getBalance() {
        return balance;
    }

    public static void main(String[] args) {
        BankTransfer sender = new BankTransfer("Asha", 500);
        BankTransfer receiver = new BankTransfer("Dev", 100);
        sender.transferTo(receiver, 150);
        System.out.println(sender.getBalance() + ", " + receiver.getBalance());
    }
}
