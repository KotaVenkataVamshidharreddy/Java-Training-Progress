// Q2: Number Format Practice practice for exception-practice.
public class NumberFormatPractice {
    public static void main(String[] args) {
        try {
            System.out.println(Integer.parseInt("12a"));
        }
        catch (NumberFormatException e) {
            System.out.println("Input was not numeric");
        }
    }
}
