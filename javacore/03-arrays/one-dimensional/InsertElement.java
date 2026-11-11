// Practice 5: Insert Element: InsertElement a small example for one-dimensional practice.
public class InsertElement {
    public static void main(String[] args) {

        int[] arr = {10, 20, 30, 40, 0};
        int insert = 25;
        int position = 2;

        for (int i = arr.length - 1; i > position; i--) {
            arr[i] = arr[i - 1];
        }

        arr[position] = insert;

        System.out.println("After insertion:");

        for (int num : arr) {
            System.out.print(num + " ");
        }
    }
}
