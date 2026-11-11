// Q10: Practise Two Map Merge in map.
public class TwoMapMerge {
    public static void main(String[] args) {
        java.util.Map<String, Integer> a = java.util.Map.of("x", 2), b = java.util.Map.of("y", 3);
        java.util.Map<String, Integer> merged = new java.util.HashMap<>(a);
        merged.putAll(b);
        System.out.println(merged);
    }
}
