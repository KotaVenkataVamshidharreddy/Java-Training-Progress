// Q7: Practise Partition Numbers in collection-practice.
public class PartitionNumbers {
    public static void main(String[] args) {
        java.util.Map<Boolean, java.util.List<Integer>> groups = java.util.stream.Stream.of(1, 2, 3, 4, 5).collect(java.util.stream.Collectors.partitioningBy(n->n%2==0));
        System.out.println(groups);
    }
}
