// Q10: Practise Collection Pipeline in collection-practice.
public class CollectionPipeline {
    public static void main(String[] args) {
        java.util.List<Integer> result = java.util.List.of(1, 2, 3, 4, 5).stream().filter(n->n>2).map(n->n * n).collect(java.util.stream.Collectors.toList());
        System.out.println(result);
    }
}
