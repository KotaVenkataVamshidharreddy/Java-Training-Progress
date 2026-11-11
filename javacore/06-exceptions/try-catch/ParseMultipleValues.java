public class ParseMultipleValues {
    public static void main(String[] args) {
        String[] values = {"12", "hello", "25", "4.5"};

        for (String value : values) {
            try {
                int number = Integer.parseInt(value);
                System.out.println("Parsed value: " + number);
            } catch (NumberFormatException exception) {
                System.out.println("Could not parse: " + value);
            }
        }
    }
}
