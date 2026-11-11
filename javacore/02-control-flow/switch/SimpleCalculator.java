// Q2: Use switch to perform a selected arithmetic operation.
public class SimpleCalculator {
    public static void main(String[] args) {
        double left = 24, right = 6; char operation = '/';
        switch (operation) {
            case '+' -> System.out.println(left + right);
            case '-' -> System.out.println(left - right);
            case '*' -> System.out.println(left * right);
            case '/' -> System.out.println(right == 0 ? "Cannot divide by zero" : left / right);
            default -> System.out.println("Unknown operation");
        }
    }
}
