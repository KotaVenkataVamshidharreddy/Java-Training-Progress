// Q1: Print numbers 1 to 20, skipping multiples of 3.
public class SkipMultiples {
    public static void main(String[] args) {
        for (int n = 1; n <= 20; n++) {
            if (n % 3 == 0) continue;
            System.out.print(n + " ");
        }
    }
}
