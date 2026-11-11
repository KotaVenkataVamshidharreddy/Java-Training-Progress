// Q2: Use an abstract base class with a shared field and abstract salary calculation.
abstract class StaffMember {
    String name;
    StaffMember(String name) {
        this.name = name;
    }
    abstract double monthlyPay();
}
public class EmployeePay extends StaffMember {
    EmployeePay(String name) {
        super(name);
    }
    @Override double monthlyPay() {
        return 42000;
    }
    public static void main(String[] args) {
        EmployeePay e = new EmployeePay("Ira");
        System.out.println(e.name + ": " + e.monthlyPay());
    }
}
