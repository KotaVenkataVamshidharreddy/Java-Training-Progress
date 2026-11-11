// Q2: Practise Remove Duplicates From List in list.
public class RemoveDuplicatesFromList {
    public static void main(String[] args) {
        java.util.List<Integer> values = new java.util.ArrayList<>(java.util.List.of(2, 3, 2, 5));
        values.remove(Integer.valueOf(2));
        System.out.println(values);
    }
}
