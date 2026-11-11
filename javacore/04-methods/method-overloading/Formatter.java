// Q2: Overload a display method for text and integer values.
public class Formatter {
    static void display(String value) {
        System.out.println("Text: " + value);
    }
    static void display(int value) {
        System.out.println("Number: " + value);
    }
    static void display(String label, double value) {
        System.out.printf("%s: %.2f%n", label, value);
    }
    public static void main(String[] args) {
        display("Java");
        display(42);
        display("Price", 19.5);
    }
}
