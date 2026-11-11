public class SumRecursion {
    static int sumTo(int number) {
        if (number < 0) {
            throw new IllegalArgumentException("Number must not be negative.");
        }
        if (number == 0) {
            return 0;
        }
        return number + sumTo(number - 1);
    }
    public static void main(String[] args) {
        System.out.println(sumTo(6));
    }
}
