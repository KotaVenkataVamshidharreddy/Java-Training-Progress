// Q2: Simulate guesses until the secret number is reached.
public class GuessLoop {
    public static void main(String[] args) {
        int secret = 17;
        int[] guesses = {8, 20, 17};
        int index = 0;
        while (index < guesses.length && guesses[index] != secret) {
            System.out.println(guesses[index] < secret ? "Too low" : "Too high");
            index++;
        }
        System.out.println(index < guesses.length ? "Correct!" : "Out of guesses");
    }
}
