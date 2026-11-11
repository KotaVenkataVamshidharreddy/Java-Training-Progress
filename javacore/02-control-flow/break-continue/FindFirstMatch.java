// Q2: Search a list and stop at the first value above a threshold.
public class FindFirstMatch {
    public static void main(String[] args) {
        int[] values = {4, 9, 12, 7, 21}; int threshold = 10;
        for (int value : values) {
            if (value > threshold) { System.out.println("First match: " + value); break; }
        }
    }
}
