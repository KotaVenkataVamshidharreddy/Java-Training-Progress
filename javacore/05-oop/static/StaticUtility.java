// Q2: Create a static utility method and a constant.
public class StaticUtility {
    static final double KM_PER_MILE = 1.60934;
    static double toKilometers(double miles) {
        return miles * KM_PER_MILE;
    }
    public static void main(String[] args) {
        System.out.println(toKilometers(5));
    }
}
