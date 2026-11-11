public class FindIndexMethod {
    static int findIndex(int[] numbers, int target) {
        for (int index = 0; index < numbers.length; index ++ ) {
            {
                if (numbers[index] == target) {
                    return index;
                }
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        int[] values = {
            5, 12, 7, 20
        }
        ;
        System.out.println(findIndex(values, 7));
    }
}
