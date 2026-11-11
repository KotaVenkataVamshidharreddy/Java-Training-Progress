// Q1: Find the sum of the digits of a positive integer.
public class DigitSum {
    public static void main(String[] args) {
        int number = 5832, sum = 0;
        while (number > 0) { sum += number % 10; number /= 10; }
        System.out.println("Digit sum: " + sum);
    }
}
