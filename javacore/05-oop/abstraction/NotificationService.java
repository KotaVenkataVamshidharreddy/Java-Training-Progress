// Q2: Depend on an abstraction to send different notification types.
interface Notifier {
    void send(String message);
}
class EmailNotifier implements Notifier {
    public void send(String message) {
        System.out.println("Email: " + message);
    }
}
public class NotificationService {
    static void notify(Notifier notifier, String message) {
        notifier.send(message);
    }
    public static void main(String[] args) {
        notify(new EmailNotifier(), "Your order shipped");
    }
}
