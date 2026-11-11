// Q5: Password Policy Exception Demo practice for custom-exceptions.
public class PasswordPolicyExceptionDemo {
    static class InvalidAgeException extends Exception {
        InvalidAgeException(String m) {
            super(m);
        }
    }
    static class InsufficientFundsException extends Exception {
        InsufficientFundsException(String m) {
            super(m);
        }
    }
    static class InvalidScoreException extends Exception {
        InvalidScoreException(String m) {
            super(m);
        }
    }
    static class ProductNotFoundException extends Exception {
        ProductNotFoundException(String m) {
            super(m);
        }
    }
    static class PasswordPolicyException extends Exception {
        PasswordPolicyException(String m) {
            super(m);
        }
    }
    static void checkAge(int n) throws InvalidAgeException {
        if (n<18) throw new InvalidAgeException("Age must be 18+");
    }
    static void withdraw(double a, double b) throws InsufficientFundsException {
        if (a>b) throw new InsufficientFundsException("Insufficient funds");
    }
    static void validateScore(int n) throws InvalidScoreException {
        if (n<0||n>100) throw new InvalidScoreException("Score must be 0-100");
    }
    static void findProduct(String id) throws ProductNotFoundException {
        throw new ProductNotFoundException("Not found: " + id);
    }
    static void validatePassword(String p) throws PasswordPolicyException {
        if (p.length()<8) throw new PasswordPolicyException("Password too short");
    }
    public static void main(String[] args) {
        try {
            validatePassword("abc");
        }
        catch (PasswordPolicyException e) {
            System.out.println(e.getMessage());
        }
    }
}
