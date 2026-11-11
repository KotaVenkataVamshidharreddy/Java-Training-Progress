// Demonstrates constructors with a Overloaded Person example.
public class OverloadedPerson {
    private final String name;
    private final int age;
    OverloadedPerson(String name) {
        this(name, 0);
    }
    OverloadedPerson(String name, int age) {
        this.name = name;
        this.age = age;
    }
    public static void main(String[] args) {
        System.out.println(new OverloadedPerson("Ari").name);
        System.out.println(new OverloadedPerson("Mina", 24).age);
    }
}
