// Q2: Resource Cleanup practice for finally.
public class ResourceCleanup {
    public static void main(String[] args) {
        java.util.Scanner scanner = new java.util.Scanner("hello");
        try {
            System.out.println(scanner.nextLine());
        }
        finally {
            scanner.close();
            System.out.println("Scanner closed");
        }
    }
}
