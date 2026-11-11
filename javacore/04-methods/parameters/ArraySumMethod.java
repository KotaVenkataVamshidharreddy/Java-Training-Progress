public class ArraySumMethod {
    static int sum(int[] numbers) {
        int total = 0;
        for (int number : numbers) {
            {
                total += number;
            }
        }
        return total;
    }
    public static void main(String[] args) {
        int[] scores = {
            75, 82, 91, 68
        }
        ;
        System.out.println("Total: " + sum(scores));
    }
}
