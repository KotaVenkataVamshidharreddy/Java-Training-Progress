public class IsPrimeMethod {
    static boolean isPrime(int number) {
        if (number < 2) {
            return false;
        }
        for (int divisor = 2; divisor <= Math.sqrt(number); divisor ++ ) {
            if (number % divisor == 0) {
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args) {
        int number = 29;
        System.out.println(number + " is prime: " + isPrime(number));
    }
}
