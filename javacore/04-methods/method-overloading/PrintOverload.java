// Practice 4: Print Overload: PrintOverload a small example for method-overloading practice.
public class PrintOverload {
    void print(int num) {
        System.out.println("Integer: " + num);
    }
    void print(String text) {
        System.out.println("String: " + text);
    }
    void print(double num) {
        System.out.println("Double: " + num);
    }
    void print(int a, int b) {
        System.out.println("Sum: " + (a + b));
    }
    public static void main(String[] args) {
        PrintOverload obj = new PrintOverload();
        obj.print(10);
        obj.print("Hello Java");
        obj.print(10.5);
        obj.print(10, 20);
    }
}
