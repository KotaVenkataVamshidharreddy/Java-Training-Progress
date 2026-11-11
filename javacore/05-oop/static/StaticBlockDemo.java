// Demonstrates static with a Static Block Demo example.
public class StaticBlockDemo {
    static final String APPLICATION_NAME;
    static {
        APPLICATION_NAME = "Java Training";
    }
    public static void main(String[] args) {
        System.out.println(APPLICATION_NAME);
    }
}
