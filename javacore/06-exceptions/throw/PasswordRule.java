// Q4: Password Rule practice for throw.
public class PasswordRule {
    public static void main(String[] args) {
        String password = "short";
        if (password.length() < 8) throw new IllegalArgumentException("Password needs 8 characters");
    }
}
