// Q1: Write a method that converts Celsius to Fahrenheit.
public class TemperatureConverter {
    static double toFahrenheit(double celsius)
    {
        return celsius * 9 / 5 + 32;
    }
    public static void main(String[] args) {
        System.out.println(toFahrenheit(25));
    }
}
