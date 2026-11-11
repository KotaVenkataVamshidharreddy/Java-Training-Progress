// Demonstrates polymorphism with a Notification Dispatch example.
public class NotificationDispatch {
    static class Notification {
        void send(String message) {
            System.out.println("Notification: " + message);
        }
    }
    static class EmailNotification extends Notification {
        @Override
        void send(String message) {
            System.out.println("Email sent: " + message);
        }
    }
    public static void main(String[] args) {
        Notification notification = new EmailNotification();
        notification.send("Your order is ready");
    }
}
