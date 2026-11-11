public class PolymorphicArray {
    static class Shape {
        double area() {
            return 0;
        }
    }

    static class Circle extends Shape {
        @Override
        double area() {
            return Math.PI * 2 * 2;
        }
    }

    static class Rectangle extends Shape {
        @Override
        double area() {
            return 4 * 5;
        }
    }

    public static void main(String[] args) {
        Shape[] shapes = {new Circle(), new Rectangle()};
        for (Shape shape : shapes) {
            System.out.println(shape.area());
        }
    }
}
