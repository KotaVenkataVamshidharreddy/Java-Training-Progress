// Q1: Read File Throws practice for throws.
public class ReadFileThrows {
    static int parseNumber(String s) {
        return Integer.parseInt(s);
    }
    static void save() throws java.io.IOException {
        throw new java.io.IOException("demo");
    }
    static void validate(String s) {
        if (s.isBlank()) throw new IllegalArgumentException("Value is blank");
    }
    static void outer() throws java.io.IOException {
        save();
    }
    public static void main(String[] args) {
        try {
            java.nio.file.Files.readAllLines(java.nio.file.Path.of("missing.txt"));
        }
        catch (java.io.IOException e) {
            System.out.println("Read failed: " + e.getClass().getSimpleName());
        }
    }
}
