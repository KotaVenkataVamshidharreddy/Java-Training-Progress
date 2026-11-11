// Q2: Demonstrate a final method that subclasses inherit but cannot override.
class BaseMessage {
    final String format(String text) {
        return "[INFO] " + text;
    }
}
public class FinalMethodDemo extends BaseMessage {
    public static void main(String[] args) {
        System.out.println(new FinalMethodDemo().format("Ready"));
    }
}
