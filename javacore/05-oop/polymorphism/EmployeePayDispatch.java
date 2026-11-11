// Demonstrates polymorphism with a Employee Pay Dispatch example.
public class EmployeePayDispatch {
    static class Employee {
        double monthlyPay() {
            return 0;
        }
    }
    static class SalariedEmployee extends Employee {
        @Override
        double monthlyPay() {
            return 45000;
        }
    }
    public static void main(String[] args) {
        Employee employee = new SalariedEmployee();
        System.out.println(employee.monthlyPay());
    }
}
