// Practice 6: Delete Element: DeleteElement a small example for one-dimensional practice.
public class DeleteElement {
    public static void main(String[] args) {

        int[] arr = {10, 20, 30, 40, 50};
        int delete = 30;

        int index = -1;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == delete) {
                index = i;
                break;
            }
        }

        if (index == -1) {
            System.out.println("Element not found");
        } else {
            for (int i = index; i < arr.length - 1; i++) {
                arr[i] = arr[i + 1];
            }

            System.out.println("After deletion:");

            for (int i = 0; i < arr.length - 1; i++) {
                System.out.print(arr[i] + " ");
            }
        }
    }
}