// Practice 5: Multiplication Grid: MultiplicationGrid a small example for for-loop practice.
public class MultiplicationGrid {
    static class Learner { private final String name; private int score = 80; Learner(String name) { this.name = name; } void setScore(int score) { if (score >= 0 && score <= 100) this.score = score; } void describe() { System.out.println(name + " is practising for-loop"); } String summary() { return name + " score=" + score; } }
    public static void main(String[] args) {
        int limit = 10; int result = 0; for (int n = 1; n <= limit; n++) { if (n % 2 == 0) result += n; } System.out.println("Even-number total up to " + limit + " = " + result);
    }
}
