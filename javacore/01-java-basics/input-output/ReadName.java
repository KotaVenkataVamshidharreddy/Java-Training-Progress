// Q1: Read a name from the console and greet the user.
import java.util.Scanner;
public class ReadName {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter your name: ");
            String name = input.nextLine();
            System.out.println("Welcome, " + name + "!");
        }
    }
}
