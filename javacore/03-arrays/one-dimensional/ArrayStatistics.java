// Q1: Find minimum, maximum, and average in an integer array.
public class ArrayStatistics {
    public static void main(String[] args) {
        int[] numbers = {8, 2, 15, 6, 9}; int min = numbers[0], max = numbers[0], sum = 0;
        for (int n : numbers) { min = Math.min(min, n); max = Math.max(max, n); sum += n; }
        System.out.printf("min=%d max=%d average=%.2f%n", min, max, (double) sum / numbers.length);
    }
}
