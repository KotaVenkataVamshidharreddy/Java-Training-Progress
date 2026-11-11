// Q2: Find the second-largest distinct value.
public class SecondLargest {
    public static void main(String[] args) {
        int[] values = {12, 5, 12, 9, 3}; Integer largest = null, second = null;
        for (int n : values) {
            if (largest == null || n > largest) { if (largest != null) second = largest; largest = n; }
            else if (n != largest && (second == null || n > second)) second = n;
        }
        System.out.println(second == null ? "No second distinct value" : second);
    }
}
