// Q1: Practise Word Frequency in map.
public class WordFrequency {
    public static void main(String[] args) {
        String[] words = {
            "java", "code", "java", "map"
        }
        ;
        java.util.Map<String, Integer> counts = new java.util.HashMap<>();
        for (String w:words) {
            counts.merge(w, 1, Integer::sum);
        }
        System.out.println(counts);
    }
}
