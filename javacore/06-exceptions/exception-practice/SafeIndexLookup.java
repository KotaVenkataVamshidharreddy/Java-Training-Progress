// Q9: Safe Index Lookup practice for exception-practice.
public class SafeIndexLookup {
    public static void main(String[] args) {
        int[] a = {
            10, 20
        }
        ;
        int i = 1;
        System.out.println(i>=0&&i<a.length?a[i]:"Invalid index");
    }
}
