// Q3: Practise Sort Names in list.
public class SortNames {
    public static void main(String[] args) {
        java.util.List<String> names = new java.util.ArrayList<>(java.util.List.of("Zoe", "Ari", "Mina"));
        java.util.Collections.sort(names);
        System.out.println(names);
    }
}
