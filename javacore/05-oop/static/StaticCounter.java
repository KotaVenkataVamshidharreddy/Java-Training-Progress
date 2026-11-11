// Demonstrates static with a Static Counter example.
public class StaticCounter {
    private static int createdCount = 0;
    StaticCounter() {
        createdCount ++ ;
    }
    public static void main(String[] args) {
        new StaticCounter();
        new StaticCounter();
        System.out.println("Objects created: " + createdCount);
    }
}
