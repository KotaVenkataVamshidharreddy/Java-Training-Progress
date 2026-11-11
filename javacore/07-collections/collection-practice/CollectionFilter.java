// Q1: Practise Collection Filter in collection-practice.
public class CollectionFilter {
    public static void main(String[] args) {
        java.util.List.of(4, 9, 12, 3, 15).stream().filter(n->n>8).forEach(System.out::println);
    }
}
