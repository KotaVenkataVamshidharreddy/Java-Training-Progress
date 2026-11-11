// Q6: Input Validation Practice practice for exception-practice.
public class InputValidationPractice {
    public static void main(String[] args) {
        String email = "user@example.com";
        if (!email.contains("@")) throw new IllegalArgumentException("Invalid email");
        System.out.println("Accepted");
    }
}
