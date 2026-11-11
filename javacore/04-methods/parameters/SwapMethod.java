public class SwapMethod {
    static int[] swap(int first, int second) {
        return new int[] {
            second, first
        }
        ;
    }
    public static void main(String[] args) {
        int[] swapped = swap(12, 30);
        System.out.println("First: " + swapped[0]);
        System.out.println("Second: " + swapped[1]);
    }
}
