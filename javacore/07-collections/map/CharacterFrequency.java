public class CharacterFrequency {
    public static void main(String[] args) {
        String word = "banana";
        java.util.Map<Character, Integer> frequencies = new java.util.HashMap<>();

        for (char letter : word.toCharArray()) {
            frequencies.merge(letter, 1, Integer::sum);
        }

        System.out.println(frequencies);
    }
}
