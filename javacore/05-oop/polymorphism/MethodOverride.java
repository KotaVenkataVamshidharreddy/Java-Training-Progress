// Q1: Override a method so each subclass provides its own behavior.
class Shape {
    double area() {
        return 0;
    }
}
public class MethodOverride extends Shape {
    double radius = 3;
    @Override double area() {
        return Math.PI * radius * radius;
    }
    public static void main(String[] args) {
        System.out.println(new MethodOverride().area());
    }
}
