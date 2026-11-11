// Q7: Nested Try Practice practice for exception-practice.
public class NestedTryPractice {
    public static void main(String[] args) {
        try {
            int[] a = {
                1
            }
            ;
            try {
                System.out.println(a[2]);
            }
            catch (ArrayIndexOutOfBoundsException e) {
                System.out.println("Bad index");
            }
        }
        catch (RuntimeException e) {
            System.out.println("Other failure");
        }
    }
}
