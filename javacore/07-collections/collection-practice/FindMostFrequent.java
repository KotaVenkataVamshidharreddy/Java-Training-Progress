public class FindMostFrequent {
    public static void main(String[] args) {
        String[] words = {"red", "blue", "red", "green", "red", "blue"};
        java.util.Map<String, Integer> frequencies = new java.util.HashMap<>();

        for (String word : words) {
            frequencies.merge(word, 1, Integer::sum);
        }

        String mostFrequentWord = null;
        int highestFrequency = 0;
        for (java.util.Map.Entry<String, Integer> entry : frequencies.entrySet()) {
            if (entry.getValue() > highestFrequency) {
                mostFrequentWord = entry.getKey();
                highestFrequency = entry.getValue();
            }
        }

        System.out.println(mostFrequentWord + ": " + highestFrequency);
    }
}
