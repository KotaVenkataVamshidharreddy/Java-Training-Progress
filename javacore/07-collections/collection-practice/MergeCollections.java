// Q4: Practise Merge Collections in collection-practice.
public class MergeCollections {
    public static void main(String[] args) {
        java.util.Set<Integer> merged = new java.util.TreeSet<>(java.util.List.of(1, 3));
        merged.addAll(java.util.List.of(2, 3, 4));
        System.out.println(merged);
    }
}
