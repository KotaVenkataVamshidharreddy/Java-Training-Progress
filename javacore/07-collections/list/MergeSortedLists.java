// Q9: Practise Merge Sorted Lists in list.
public class MergeSortedLists {
    public static void main(String[] args) {
        java.util.List<Integer> merged = new java.util.ArrayList<>(java.util.List.of(1, 4, 7));
        merged.addAll(java.util.List.of(2, 3, 8));
        java.util.Collections.sort(merged);
        System.out.println(merged);
    }
}
