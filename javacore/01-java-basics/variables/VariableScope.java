// Q4: Demonstrate local, instance, and static variables.
public class VariableScope {
    static String company = "Northwind";
    String employee = "Mina";
    void printDetails() {
        int years = 3;
        System.out.println(employee + " at " + company + " for " + years + " years");
    }
    public static void main(String[] args) { new VariableScope().printDetails(); }
}
