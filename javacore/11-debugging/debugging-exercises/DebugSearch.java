// Q5: Practise Debug Search.
public class DebugSearch {
    static int factorial(int n) {
        return n<=1?1:n * factorial(n-1);
    }
    public static void main(String[] args) {
        int[] a = {
            1, 3, 7, 9
        }
        ;
        int target = 7, low = 0, high = a.length-1, result = -1;
        while (low<=high) {
            int mid = low + (high-low) / 2;
            if (a[mid]==target) {
                result = mid;
                break;
            }
            if (a[mid]<target)low = mid + 1;
            else high = mid-1;
        }
        System.out.println(result);
    }
}
