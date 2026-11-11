// Q2: Keep asking (simulated inputs) until a valid score is received.
public class ValidateRange {
    public static void main(String[] args) {
        int[] attempts = {-4, 120, 78}; int index = 0, score;
        do {
            score = attempts[index++];
            System.out.println("Tried: " + score);
        } while ((score < 0 || score > 100) && index < attempts.length);
        System.out.println("Accepted score: " + score);
    }
}
