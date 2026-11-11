// Q2: Compare integer and floating-point values and show widening.
public class TypeRanges {
    public static void main(String[] args) {
        int count = 7;
        double preciseCount = count;
        char letter = 'A';
        int codePoint = letter;
        System.out.println("Widened int: " + preciseCount + ", character code: " + codePoint);
        System.out.println("int bytes: " + Integer.BYTES + ", double bytes: " + Double.BYTES);
    }
}
