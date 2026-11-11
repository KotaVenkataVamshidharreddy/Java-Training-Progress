// Demonstrates constructors with a Constructor Delegation example.
public class ConstructorDelegation {
    private final String name;
    private final int level;
    ConstructorDelegation(String name) {
        this(name, 1);
    }
    ConstructorDelegation(String name, int level) {
        this.name = name;
        this.level = level;
    }
    public static void main(String[] args) {
        ConstructorDelegation user = new ConstructorDelegation("Sam");
        System.out.println(user.name + " level " + user.level);
    }
}
