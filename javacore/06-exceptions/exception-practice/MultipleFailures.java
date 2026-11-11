public class MultipleFailures {
    public static void main(String[] args) {
        String[] inputs = {"3", "bad", "0"};

        for (String input : inputs) {
            try {
                int divisor = Integer.parseInt(input);
                System.out.println(100 / divisor);
            } catch (RuntimeException exception) {
                System.out.println("Could not process " + input);
            }
        }
    }
}
