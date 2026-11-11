// Q2: Return the average of an integer array and handle an empty array.
public class Statistics {
    static double average(int[] numbers) {
        if (numbers.length == 0) {
            return 0;
        }

        int sum = 0;
        for (int number : numbers) {
            sum += number;
        }
        return (double) sum / numbers.length;
    }

    public static void main(String[] args) {
        int[] scores = {4, 8, 10};
        System.out.println("Average: " + average(scores));
    }
}
