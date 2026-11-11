// Q3: Array Access Practice practice for exception-practice.
public class ArrayAccessPractice {
    public static void main(String[] args) {
        int[] values = {
            6, 7
        }
        ;
        try {
            System.out.println(values[3]);
        }
        catch (IndexOutOfBoundsException e) {
            System.out.println("Choose index 0 or 1");
        }
    }
}
