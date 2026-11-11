public class PasswordField {
    private String password;

    public void setPassword(String password) {
        if (password == null || password.length() < 8) {
            throw new IllegalArgumentException("Password must be at least 8 characters.");
        }
        this.password = password;
    }

    public boolean matches(String candidate) {
        return password != null && password.equals(candidate);
    }

    public static void main(String[] args) {
        PasswordField field = new PasswordField();
        field.setPassword("javaPractice8");
        System.out.println("Correct password: " + field.matches("javaPractice8"));
    }
}
