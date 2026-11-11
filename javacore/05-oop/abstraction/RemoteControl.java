// Q1: Hide implementation details behind a simple remote-control API.
class Television {
    private boolean on;
    void powerOn() {
        on = true;
    }
    boolean isOn() {
        return on;
    }
}
public class RemoteControl {
    public static void main(String[] args) {
        Television tv = new Television();
        tv.powerOn();
        System.out.println("TV on: " + tv.isOn());
    }
}
