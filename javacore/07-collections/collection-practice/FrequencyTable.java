// Q8: Practise Frequency Table in collection-practice.
public class FrequencyTable {
    public static void main(String[] args) {
        java.util.Map<Integer, Long> f = java.util.stream.Stream.of(2, 2, 3, 3, 3).collect(java.util.stream.Collectors.groupingBy(n->n, java.util.stream.Collectors.counting()));
        System.out.println(f);
    }
}
