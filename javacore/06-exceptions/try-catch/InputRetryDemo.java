public class InputRetryDemo {
    public static void main(String[] args) {
        String[] attempts = {"not a number", "18"};
        int age = -1;

        for (String attempt : attempts) {
            try {
                age = Integer.parseInt(attempt);
                break;
            } catch (NumberFormatException exception) {
                System.out.println("Enter a whole number: " + attempt);
            }
        }

        if (age >= 0) {
            System.out.println("Accepted age: " + age);
        }
    }
}
