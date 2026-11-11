public class PowerRecursion {
    static long power(int base, int exponent) {
        if (exponent < 0) {
            throw new IllegalArgumentException("Exponent must not be negative.");
        }
        if (exponent == 0) {
            return 1;
        }
        return base * power(base, exponent - 1);
    }
    public static void main(String[] args) {
        System.out.println(power(2, 7));
    }
}
