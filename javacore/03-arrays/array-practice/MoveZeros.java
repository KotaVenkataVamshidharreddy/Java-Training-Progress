// Practice 4: Move Zeros: MoveZeros a small example for array-practice practice.
public class MoveZeros {
    public static void main(String[] args) {

        int[] arr = {0, 1, 0, 3, 12};

        int index = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != 0) {
                arr[index] = arr[i];
                index++;
            }
        }

        while (index < arr.length) {
            arr[index] = 0;
            index++;
        }

        System.out.println(java.util.Arrays.toString(arr));
    }
}
