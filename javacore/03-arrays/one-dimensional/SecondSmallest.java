// Practice 3: Second Smallest: SecondSmallest a small example for one-dimensional practice.
public class SecondSmallest {
    public static void main(String[] args) {

        int[] arr = {10, 5, 20, 3, 8, 3};

        int smallest = Integer.MAX_VALUE;
        int secondSmallest = Integer.MAX_VALUE;

        for (int num : arr) {

            if (num < smallest) {

                secondSmallest = smallest;
                smallest = num;

            } else if (num < secondSmallest && num != smallest) {

                secondSmallest = num;
            }
        }

        if (secondSmallest == Integer.MAX_VALUE) {
            System.out.println("No second smallest element");
        } else {
            System.out.println("Second Smallest = " + secondSmallest);
        }
    }
}