// Q2: Print all prime numbers up to a limit.
public class PrimeNumbers {
    public static void main(String[] args) {
        int limit = 30;
        for (int n = 2; n <= limit; n++) {
            boolean prime = true;
            for (int d = 2; d * d <= n; d++) if (n % d == 0) { prime = false; break; }
            if (prime) System.out.print(n + " ");
        }
        System.out.println();
    }
}
