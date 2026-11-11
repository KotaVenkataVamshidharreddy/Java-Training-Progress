// Demonstrates constructors with a Employee Constructor example.
public class EmployeeConstructor {
    private final String name;
    private final int employeeId;
    EmployeeConstructor(String name, int employeeId) {
        this.name = name;
        this.employeeId = employeeId;
    }
    public static void main(String[] args) {
        EmployeeConstructor employee = new EmployeeConstructor("Dev", 108);
        System.out.println(employee.name + " #" + employee.employeeId);
    }
}
