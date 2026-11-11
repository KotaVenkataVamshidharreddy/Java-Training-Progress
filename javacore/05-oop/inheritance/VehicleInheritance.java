// Demonstrates inheritance with a Vehicle Inheritance example.
public class VehicleInheritance {
    static class Vehicle {
        void start() {
            System.out.println("Vehicle started");
        }
    }
    static class Car extends Vehicle {
        void playRadio() {
            System.out.println("Radio on");
        }
    }
    public static void main(String[] args) {
        Car car = new Car();
        car.start();
        car.playRadio();
    }
}
