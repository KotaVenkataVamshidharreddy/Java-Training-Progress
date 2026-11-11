// Q2: Parse Number Throws practice for throws.
public class ParseNumberThrows {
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
            System.out.println(parseNumber("123"));
        }
        catch (NumberFormatException e) {
            System.out.println("Invalid number");
        }
    }
}
