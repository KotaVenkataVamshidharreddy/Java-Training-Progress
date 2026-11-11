// Demonstrates this keyword with a This Method Chain example.
public class ThisMethodChain {
    private final String name;
    ThisMethodChain(String name) {
        this.name = name;
    }
    void printName() {
        System.out.println(name);
    }
    void display() {
        this.printName();
    }
    public static void main(String[] args) {
        new ThisMethodChain("Asha").display();
    }
}
