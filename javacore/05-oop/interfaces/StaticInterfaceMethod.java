// Demonstrates interfaces with a Static Interface Method example.
public class StaticInterfaceMethod {
    interface UnitConverter {
        static double milesToKilometers(double miles) {
            return miles * 1.60934;
        }
    }
    public static void main(String[] args) {
        System.out.println(UnitConverter.milesToKilometers(5));
    }
}
