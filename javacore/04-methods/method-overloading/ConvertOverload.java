public class ConvertOverload {
    static double convert(double celsius) {
        return celsius * 9 / 5 + 32;
    }
    static double convert(double miles, boolean toKilometers) {
        if (toKilometers) {
            return miles * 1.60934;
        }
        return miles / 1.60934;
    }
    public static void main(String[] args) {
        System.out.println("25 C in F: " + convert(25));
        System.out.println("5 miles in km: " + convert(5, true));
    }
}
