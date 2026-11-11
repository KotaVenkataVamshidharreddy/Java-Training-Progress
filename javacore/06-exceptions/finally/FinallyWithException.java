// Q4: Finally With Exception practice for finally.
public class FinallyWithException {
    public static void main(String[] args) {
        try {
            throw new IllegalStateException("demo");
        }
        catch (IllegalStateException e) {
            System.out.println(e.getMessage());
        }
        finally {
            System.out.println("Finished");
        }
    }
}
