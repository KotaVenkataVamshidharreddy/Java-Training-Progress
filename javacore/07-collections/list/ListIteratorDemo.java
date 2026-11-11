public class ListIteratorDemo {
    public static void main(String[] args) {
        java.util.List<String> names = java.util.List.of("A", "B", "C");
        java.util.ListIterator<String> iterator = names.listIterator();

        while (iterator.hasNext()) {
            int index = iterator.nextIndex();
            String name = iterator.next();
            System.out.println(index + ": " + name);
        }
    }
}
