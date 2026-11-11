// Q1: Overload area methods for circles and rectangles.
public class AreaCalculator {
    static double area(double radius) {
        return Math.PI * radius * radius;
    }
    static double area(double width, double height) {
        return width * height;
    }
    public static void main(String[] args) {
        System.out.println(area(3));
        System.out.println(area(4, 5));
    }
}
