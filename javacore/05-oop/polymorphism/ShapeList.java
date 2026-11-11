// Demonstrates polymorphism with a Shape List example.
public class ShapeList {
    interface Shape {
        double area();
    }
    static class Circle implements Shape {
        public double area() {
            return Math.PI * 3 * 3;
        }
    }
    static class Square implements Shape {
        public double area() {
            return 4 * 4;
        }
    }
    public static void main(String[] args) {
        Shape[] shapes = {
            new Circle(), new Square()
        }
        ;
        for (Shape shape : shapes) {
            {
                System.out.println(shape.area());
            }
        }
    }
}
