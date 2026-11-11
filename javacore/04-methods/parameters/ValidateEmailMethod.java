public class ValidateEmailMethod {
    static boolean isValidEmail(String email) {
        if (email == null) {
            return false;
        }
        int atIndex = email.indexOf('@');
        int dotIndex = email.lastIndexOf('.');
        return atIndex > 0 && dotIndex > atIndex + 1 && dotIndex < email.length() - 1;
    }
    public static void main(String[] args) {
        String email = "learner@example.com";
        System.out.println(email + " is valid: " + isValidEmail(email));
    }
}
