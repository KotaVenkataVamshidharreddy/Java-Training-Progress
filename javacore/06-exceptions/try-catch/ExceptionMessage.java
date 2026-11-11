// Q10: Exception Message practice for try-catch.
public class ExceptionMessage {
    public static void main(String[] args) {
        try {
            throw new java.io.IOException("disk unavailable");
        }
        catch (java.io.IOException e) {
            System.out.println(e.getClass().getSimpleName() + ": " + e.getMessage());
        }
    }
}
