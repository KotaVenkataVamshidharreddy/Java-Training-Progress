import java.util.Arrays;
public class MedianMethod {
    static double median(int[] values) {
        if (values.length == 0) {
            throw new IllegalArgumentException("The array must not be empty.");
        }
        int[] sortedValues = Arrays.copyOf(values, values.length);
        Arrays.sort(sortedValues);
        int middle = sortedValues.length / 2;
        if (sortedValues.length % 2 == 1) {
            return sortedValues[middle];
        }
        return (sortedValues[middle - 1] + sortedValues[middle]) / 2.0;
    }
    public static void main(String[] args) {
        System.out.println(median(new int[] {
            9, 2, 7, 4
        }
        ));
    }
}
