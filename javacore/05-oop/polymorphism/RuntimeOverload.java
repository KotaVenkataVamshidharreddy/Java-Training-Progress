// Demonstrates polymorphism with a Runtime Overload example.
public class RuntimeOverload {
    static int calculate(int first, int second) {
        return first + second;
    }
    static double calculate(double first, double second) {
        return first + second;
    }
    public static void main(String[] args) {
        System.out.println(calculate(3, 4));
        System.out.println(calculate(2.5, 4.5));
    }
}
