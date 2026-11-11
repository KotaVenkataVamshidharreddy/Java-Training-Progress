// Q9: Practise Map Entry Sort in map.
public class MapEntrySort {
    public static void main(String[] args) {
        java.util.Map<String, Integer> scores = new java.util.HashMap<>();
        scores.put("Mina", 88);
        scores.put("Ari", 91);
        scores.entrySet().stream().sorted(java.util.Map.Entry.comparingByValue()).forEach(System.out::println);
    }
}
