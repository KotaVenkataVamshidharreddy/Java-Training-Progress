// Demonstrates interfaces with a Default Logger example.
public class DefaultLogger {
    interface Logger {
        default void log(String message) {
            System.out.println("[INFO] " + message);
        }
    }
    static class ConsoleLogger implements Logger {
    }
    public static void main(String[] args) {
        new ConsoleLogger().log("Application started");
    }
}
