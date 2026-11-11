public class EncapsulatedScore {
    private int score;

    public int getScore() {
        return score;
    }

    public void setScore(int score) {
        if (score < 0 || score > 100) {
            throw new IllegalArgumentException("Score must be from 0 to 100.");
        }
        this.score = score;
    }

    public static void main(String[] args) {
        EncapsulatedScore result = new EncapsulatedScore();
        result.setScore(87);
        System.out.println(result.getScore());
    }
}
