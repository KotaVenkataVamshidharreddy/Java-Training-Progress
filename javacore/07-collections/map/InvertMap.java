// Q5: Practise Invert Map in map.
public class InvertMap {
    public static void main(String[] args) {
        java.util.Map<Integer, String> ids = java.util.Map.of(1, "A", 2, "B");
        java.util.Map<String, Integer> reverse = new java.util.HashMap<>();
        ids.forEach((k, v)->reverse.put(v, k));
        System.out.println(reverse);
    }
}
