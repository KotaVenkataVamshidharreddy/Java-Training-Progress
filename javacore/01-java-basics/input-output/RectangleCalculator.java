// Q2: Read dimensions and print area and perimeter.
import java.util.Scanner;
public class RectangleCalculator {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Length and width: ");
            double length = input.nextDouble(), width = input.nextDouble();
            System.out.printf("Area: %.2f%nPerimeter: %.2f%n", length * width, 2 * (length + width));
        }
    }
}
