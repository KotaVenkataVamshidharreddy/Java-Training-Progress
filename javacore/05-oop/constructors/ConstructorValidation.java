// Demonstrates constructors with a Constructor Validation example.
public class ConstructorValidation {
    private final int score;
    ConstructorValidation(int score) {
        if (score < 0 || score > 100) {
            throw new IllegalArgumentException("Score must be 0 to 100.");
        }
        this.score = score;
    }
    public static void main(String[] args) {
        System.out.println(new ConstructorValidation(85).score);
    }
}
