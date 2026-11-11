public class HandleSeveralInputs {
    public static void main(String[] args) {
        String[] inputs = {"4", "bad", "9"};
        int successes = 0;

        for (String input : inputs) {
            try {
                Integer.parseInt(input);
                successes ++ ;
            } catch (NumberFormatException exception) {
                System.out.println("Skipped " + input);
            }
        }

        System.out.println("Successes: " + successes);
    }
}
