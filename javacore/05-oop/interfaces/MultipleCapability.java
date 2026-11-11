// Demonstrates interfaces with a Multiple Capability example.
public class MultipleCapability {
    interface Reader {
        String read();
    }
    interface Writer {
        void write(String text);
    }
    static class Device implements Reader, Writer {
        public String read() {
            return "Device input";
        }
        public void write(String text) {
            System.out.println("Writing: " + text);
        }
    }
    public static void main(String[] args) {
        Device device = new Device();
        System.out.println(device.read());
        device.write("Hello");
    }
}
