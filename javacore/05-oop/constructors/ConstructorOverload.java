// Q2: Use overloaded constructors and constructor chaining.
public class ConstructorOverload {
    String name;
    double balance;
    ConstructorOverload(String name) {
        this(name, 0);
    }
    ConstructorOverload(String name, double balance) {
        this.name = name;
        this.balance = balance;
    }
    public static void main(String[] args) {
        System.out.println(new ConstructorOverload("Asha").balance);
        System.out.println(new ConstructorOverload("Dev", 500).balance);
    }
}
