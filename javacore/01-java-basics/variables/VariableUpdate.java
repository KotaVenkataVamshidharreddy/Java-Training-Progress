// Q8: Update a running total and quantity, then calculate an average.
public class VariableUpdate {
    public static void main(String[] args) {
        int total = 0, count = 0;
        total += 18; count++;
        total += 24; count++;
        total += 30; count++;
        System.out.printf("Total=%d, count=%d, average=%.1f%n", total, count, (double) total / count);
    }
}
