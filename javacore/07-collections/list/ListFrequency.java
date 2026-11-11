// Q6: Practise List Frequency in list.
public class ListFrequency {
    public static void main(String[] args) {
        java.util.Map<Integer, Long> freq = java.util.List.of(1, 2, 1, 3, 1).stream().collect(java.util.stream.Collectors.groupingBy(n->n, java.util.stream.Collectors.counting()));
        System.out.println(freq);
    }
}
