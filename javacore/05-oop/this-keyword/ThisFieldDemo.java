// Demonstrates this keyword with a This Field Demo example.
public class ThisFieldDemo {
    private final String name;
    ThisFieldDemo(String name) {
        this.name = name;
    }
    void display() {
        System.out.println(this.name);
    }
    public static void main(String[] args) {
        new ThisFieldDemo("Mina").display();
    }
}
