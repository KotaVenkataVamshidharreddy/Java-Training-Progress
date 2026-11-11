// Q1: Encapsulate balance and validate deposits and withdrawals.
public class BankAccount {
    private double balance;
    public double getBalance() {
        return balance;
    }
    public void deposit(double amount) {
        if (amount > 0) balance += amount;
    }
    public boolean withdraw(double amount) {
        if (amount <= 0 || amount > balance) return false;
        balance -= amount;
        return true;
    }
    public static void main(String[] args) {
        BankAccount account = new BankAccount();
        account.deposit(500);
        account.withdraw(125);
        System.out.println(account.getBalance());
    }
}
