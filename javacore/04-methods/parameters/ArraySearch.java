// Q2: Write a method that searches an array and returns the matching index.
public class ArraySearch {
    static int indexOf(int[] values, int target) {
        for (int i = 0; i < values.length; i ++ ) {
            if (values[i] == target) {
                return i;
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        System.out.println(indexOf(new int[] {
            3, 8, 2
        }
        , 8));
    }
}
