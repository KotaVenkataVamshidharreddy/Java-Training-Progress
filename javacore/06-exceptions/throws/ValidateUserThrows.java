// Q4: Validate User Throws practice for throws.
public class ValidateUserThrows {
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
            validate(" ");
        }
        catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }
}
