// Demonstrates interfaces with a Functional Greeting example.
public class FunctionalGreeting {
    @FunctionalInterface
    interface Greeting {
        String greet(String name);
    }
    public static void main(String[] args) {
        Greeting greeting = name -> "Hello, " + name;
        System.out.println(greeting.greet("Asha"));
    }
}
