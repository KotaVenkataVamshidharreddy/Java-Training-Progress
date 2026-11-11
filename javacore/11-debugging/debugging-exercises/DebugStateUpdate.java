// Q4: Practise Debug State Update.
public class DebugStateUpdate {
    static int factorial(int n) {
        return n<=1?1:n * factorial(n-1);
    }
    public static void main(String[] args) {
        int balance = 100;
        for (int change:new int[] { -20, 35, -10 } ) {
            balance+=change;
            System.out.println(balance);
        }
    }
}
