// Demonstrates inheritance with a Protected Member example.
public class ProtectedMember {
    static class Employee {
        protected String name = "Sam";
    }
    static class Manager extends Employee {
        void introduce() {
            System.out.println("Manager: " + name);
        }
    }
    public static void main(String[] args) {
        new Manager().introduce();
    }
}
