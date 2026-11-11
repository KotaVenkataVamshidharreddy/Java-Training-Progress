// Demonstrates inheritance with a Shape Inheritance example.
public class ShapeInheritance {
    static class Shape {
        double area() {
            return 0;
        }
    }
    static class Rectangle extends Shape {
        private final double width = 4;
        private final double height = 5;
        @Override
        double area() {
            return width * height;
        }
    }
    public static void main(String[] args) {
        System.out.println(new Rectangle().area());
    }
}
