public class GroupByInitial {
    public static void main(String[] args) {
        java.util.Map<Character, java.util.List<String>> groups = new java.util.TreeMap<>();
        String[] names = {"Ari", "Asha", "Mina"};

        for (String name : names) {
            char initial = name.charAt(0);
            groups.computeIfAbsent(initial, key -> new java.util.ArrayList<>()).add(name);
        }

        System.out.println(groups);
    }
}
