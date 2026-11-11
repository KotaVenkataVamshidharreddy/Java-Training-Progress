public class ApplianceAbstraction {
    interface Appliance {
        void turnOn();
    }

    static class Fan implements Appliance {
        public void turnOn() {
            System.out.println("Fan is running.");
        }
    }

    static void start(Appliance appliance) {
        appliance.turnOn();
    }

    public static void main(String[] args) {
        start(new Fan());
    }
}
