public class TryWithResources {
    public static void main(String[] args) {
        try (java.util.Scanner scanner = new java.util.Scanner("one two three")) {
            while (scanner.hasNext()) {
                System.out.println(scanner.next());
            }
        }
    }
}
