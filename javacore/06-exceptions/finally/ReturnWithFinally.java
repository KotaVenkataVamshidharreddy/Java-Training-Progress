// Q3: Return With Finally practice for finally.
public class ReturnWithFinally {
    public static void main(String[] args) {
        try {
            System.out.println("Returning from try");
        }
        finally {
            System.out.println("Finally runs before exit");
        }
    }
}
