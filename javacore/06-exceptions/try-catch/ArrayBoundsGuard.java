// Q3: Array Bounds Guard practice for try-catch.
public class ArrayBoundsGuard {
    public static void main(String[] args) {
        int[] values = {
            4, 8, 12
        }
        ;
        try {
            System.out.println(values[5]);
        }
        catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Index is outside the array");
        }
    }
}
