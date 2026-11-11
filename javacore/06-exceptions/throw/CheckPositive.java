// Q3: Check Positive practice for throw.
public class CheckPositive {
    public static void main(String[] args) {
        int value = -3;
        if (value <= 0) throw new IllegalArgumentException("Value must be positive");
    }
}
