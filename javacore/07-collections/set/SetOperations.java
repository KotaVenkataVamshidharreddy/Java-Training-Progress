// Q2: Practise Set Operations in set.
public class SetOperations {
    public static void main(String[] args) {
        java.util.Set<Integer> a = new java.util.HashSet<>(java.util.List.of(1, 2, 3)), b = new java.util.HashSet<>(java.util.List.of(3, 4));
        a.retainAll(b);
        System.out.println(a);
    }
}
