public class DigitSumMethod {
    static int digitSum(int number) {
        if (number < 0) {
            throw new IllegalArgumentException("Number must not be negative.");
        }
        int sum = 0;
        while (number > 0) {
            {
                sum += number % 10;
            }
            number /= 10;
        }
        return sum;
    }
    public static void main(String[] args) {
        System.out.println(digitSum(5832));
    }
}
