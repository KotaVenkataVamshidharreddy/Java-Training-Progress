// Q8: Practise Map Compute Demo in map.
public class MapComputeDemo {
    public static void main(String[] args) {
        java.util.Map<String, Integer> scores = new java.util.HashMap<>();
        scores.put("Ari", 8);
        scores.computeIfPresent("Ari", (k, v)->v + 2);
        System.out.println(scores);
    }
}
