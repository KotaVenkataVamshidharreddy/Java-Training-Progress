// Q5: Cleanup Order practice for finally.
public class CleanupOrder {
    public static void main(String[] args) {
        try {
            System.out.println("1. Open");
        }
        finally {
            System.out.println("2. Release");
        }
    }
}
