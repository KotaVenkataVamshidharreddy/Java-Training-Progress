// Q10: Calculate annual salary, monthly salary, and a savings amount.
public class SalaryBreakdown {
    public static void main(String[] args) {
        double monthlySalary = 52000;
        double annualSalary = monthlySalary * 12;
        double annualSavings = annualSalary * 0.20;
        System.out.printf("Annual: %.2f%nMonthly: %.2f%nSavings: %.2f%n", annualSalary, monthlySalary, annualSavings);
    }
}
