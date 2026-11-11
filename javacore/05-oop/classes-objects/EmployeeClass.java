// Demonstrates classes objects with a Employee Class example.
public class EmployeeClass {
    private final String name;
    private final double salary;
    EmployeeClass(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }
    void printDetails() {
        System.out.println(name + " earns " + salary);
    }
    public static void main(String[] args) {
        EmployeeClass employee = new EmployeeClass("Asha", 52000);
        employee.printDetails();
    }
}
