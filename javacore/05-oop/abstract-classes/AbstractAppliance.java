// Demonstrates abstract classes with a Abstract Appliance example.
public class AbstractAppliance {
    abstract static class Appliance {
        abstract void turnOn();
        void plugIn() {
            System.out.println("Appliance plugged in");
        }
    }
    static class Fan extends Appliance {
        @Override
        void turnOn() {
            System.out.println("Fan is on");
        }
    }
    public static void main(String[] args) {
        Appliance appliance = new Fan();
        appliance.plugIn();
        appliance.turnOn();
    }
}
