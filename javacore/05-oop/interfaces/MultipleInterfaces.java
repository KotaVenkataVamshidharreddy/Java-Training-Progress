// Q2: Implement two interfaces in one class.
interface Printable {
    void print();
}
interface Scannable {
    void scan();
}
public class MultipleInterfaces implements Printable, Scannable {
    public void print() {
        System.out.println("Printing");
    }
    public void scan() {
        System.out.println("Scanning");
    }
    public static void main(String[] args) {
        var device = new MultipleInterfaces();
        device.print();
        device.scan();
    }
}
