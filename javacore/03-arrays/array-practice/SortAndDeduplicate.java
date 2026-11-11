// Practice 9: Sort And Deduplicate: SortAndDeduplicate a small example for array-practice practice.
import java.util.Arrays;

public class SortAndDeduplicate {
    public static void main(String[] args) {

        int[] arr = {5, 2, 8, 2, 1, 5, 9, 1};

        Arrays.sort(arr);

        int index = 1;

        for (int i = 1; i < arr.length; i++) {

            if (arr[i] != arr[i - 1]) {
                arr[index] = arr[i];
                index++;
            }
        }

        System.out.println("Sorted and Deduplicated:");

        for (int i = 0; i < index; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
