// Q1: Validate Age practice for throw.
public class ValidateAge {
    public static void main(String[] args) {
        int age = 15;
        if (age < 18) throw new IllegalArgumentException("Must be 18 or older");
        System.out.println("Eligible");
    }
}
