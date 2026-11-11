// Demonstrates access modifiers with a Package Access example.
public class PackageAccess {
    String message = "Visible within this package";
    public static void main(String[] args) {
        PackageAccess example = new PackageAccess();
        System.out.println(example.message);
    }
}
