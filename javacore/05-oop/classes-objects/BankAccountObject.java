// Demonstrates classes objects with a Bank Account Object example.
public class BankAccountObject {
    private final String owner;
    private double balance;
    BankAccountObject(String owner, double balance) {
        this.owner = owner;
        this.balance = balance;
    }
    void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        }
    }
    void printSummary() {
        System.out.println(owner + " has " + balance);
    }
    public static void main(String[] args) {
        BankAccountObject account = new BankAccountObject("Mina", 250);
        account.deposit(100);
        account.printSummary();
    }
}
