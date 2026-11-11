// Q2: Convert numeric text safely and report invalid input.
public class SafeConversion {
    public static void main(String[] args) {
        String text = "250";
        try {
            int value = Integer.parseInt(text);
            System.out.println("Parsed value: " + value);
        } catch (NumberFormatException ex) {
            System.out.println("Not a valid integer: " + text);
        }
    }
}
