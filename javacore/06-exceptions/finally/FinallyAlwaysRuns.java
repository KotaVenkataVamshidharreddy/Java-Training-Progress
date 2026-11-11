// Q1: Finally Always Runs practice for finally.
public class FinallyAlwaysRuns {
    public static void main(String[] args) {
        try {
            System.out.println("Work in try");
        }
        finally {
            System.out.println("Cleanup always runs");
        }
    }
}
