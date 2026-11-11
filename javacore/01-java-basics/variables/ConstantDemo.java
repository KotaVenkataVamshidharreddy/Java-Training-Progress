// Q6: Use constants to calculate the area and circumference of a circle.
public class ConstantDemo {
    public static void main(String[] args) {
        final double PI = 3.141592653589793;
        double radius = 6.5;
        System.out.printf("Area: %.2f%nCircumference: %.2f%n", PI * radius * radius, 2 * PI * radius);
    }
}
