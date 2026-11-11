// Q10: Practise List To Array in list.
public class ListToArray {
    public static void main(String[] args) {
        Integer[] values = java.util.List.of(3, 6, 9).toArray(new Integer[0]);
        System.out.println(java.util.Arrays.toString(values));
    }
}
