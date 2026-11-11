// Q2: Compare expressions with and without parentheses; use comparison and logical operators.
public class PrecedenceDemo {
    public static void main(String[] args) {
        int resultA = 10 + 4 * 3;
        int resultB = (10 + 4) * 3;
        int age = 20; boolean hasTicket = true;
        System.out.println(resultA + " vs " + resultB);
        System.out.println("Can enter: " + (age >= 18 && hasTicket));
    }
}
