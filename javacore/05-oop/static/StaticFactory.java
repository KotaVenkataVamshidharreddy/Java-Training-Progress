// Demonstrates static with a Static Factory example.
public class StaticFactory {
    private final String name;
    private StaticFactory(String name) {
        this.name = name;
    }
    static StaticFactory create(String name) {
        return new StaticFactory(name);
    }
    public static void main(String[] args) {
        System.out.println(StaticFactory.create("Created with a static factory").name);
    }
}
