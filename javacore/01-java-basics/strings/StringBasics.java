// Q1: Build a greeting and inspect its length and characters.
public class StringBasics {
    public static void main(String[] args) {
        String name = "Kavya";
        String greeting = "Hello, " + name + "!";
        System.out.println(greeting + " length=" + greeting.length());
        System.out.println("First letter=" + name.charAt(0));
    }
}
