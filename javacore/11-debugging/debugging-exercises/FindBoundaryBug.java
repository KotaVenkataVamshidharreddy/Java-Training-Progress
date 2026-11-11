// Q3: Practise Find Boundary Bug.
public class FindBoundaryBug {
    static int factorial(int n) {
        return n<=1?1:n * factorial(n-1);
    }
    public static void main(String[] args) {
        int[] a = {
            2, 4, 6, 8
        }
        ;
        for (int i = 0; i<a.length; i ++ ) {
            System.out.println(i + " -> " + a[i]);
        }
    }
}
