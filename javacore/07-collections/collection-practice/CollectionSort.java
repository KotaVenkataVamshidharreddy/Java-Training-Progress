// Q6: Practise Collection Sort in collection-practice.
public class CollectionSort {
    public static void main(String[] args) {
        java.util.List<String> names = new java.util.ArrayList<>(java.util.List.of("Zoe", "Ari", "Mina"));
        names.sort(String.CASE_INSENSITIVE_ORDER);
        System.out.println(names);
    }
}
