public class MinMaxMethod {
    static int[] findMinAndMax(int[] numbers) {
        int minimum = numbers[0];
        int maximum = numbers[0];
        for (int number : numbers) {
            {
                if (number < minimum) {
                    minimum = number;
                }
            }
            if (number > maximum) {
                maximum = number;
            }
        }
        return new int[] {
            minimum, maximum
        }
        ;
    }
    public static void main(String[] args) {
        int[] result = findMinAndMax(new int[] {
            12, 4, 27, 9
        }
        );
        System.out.println("Minimum: " + result[0]);
        System.out.println("Maximum: " + result[1]);
    }
}
