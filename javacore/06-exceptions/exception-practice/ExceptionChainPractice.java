// Q10: Exception Chain Practice practice for exception-practice.
public class ExceptionChainPractice {
    public static void main(String[] args) {
        try {
            throw new RuntimeException("service unavailable", new java.io.IOException("network"));
        }
        catch (RuntimeException e) {
            System.out.println(e.getMessage() + ": " + e.getCause().getMessage());
        }
    }
}
