// Demonstrates constructors with a Constructor Defaults example.
public class ConstructorDefaults {
    private String model;
    ConstructorDefaults() {
        model = "Unknown";
    }
    ConstructorDefaults(String model) {
        this.model = model;
    }
    public static void main(String[] args) {
        System.out.println(new ConstructorDefaults().model);
        System.out.println(new ConstructorDefaults("Civic").model);
    }
}
