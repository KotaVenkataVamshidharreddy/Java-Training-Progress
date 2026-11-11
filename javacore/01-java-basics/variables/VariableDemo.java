// Q5: Demonstrate var, final variables, and local variable shadowing.
public class VariableDemo {
    int value = 10;
    void show() {
        int value = 25; // local variable shadows the field
        var message = "Java infers this as String";
        final double TAX_RATE = 0.18;
        System.out.println("Local=" + value + ", field=" + this.value);
        System.out.println(message + ", tax=" + TAX_RATE);
    }
    public static void main(String[] args) { new VariableDemo().show(); }
}
