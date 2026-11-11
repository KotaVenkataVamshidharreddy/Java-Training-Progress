// Demonstrates constructors with a Account Constructor example.
public class AccountConstructor {
    private final String owner;
    private double balance;
    AccountConstructor(String owner, double openingBalance) {
        this.owner = owner;
        this.balance = openingBalance;
    }
    public static void main(String[] args) {
        AccountConstructor account = new AccountConstructor("Ira", 500);
        System.out.println(account.owner + " balance: " + account.balance);
    }
}
