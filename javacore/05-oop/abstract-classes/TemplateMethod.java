// Demonstrates abstract classes with a Template Method example.
public class TemplateMethod {
    abstract static class Report {
        final void generate() {
            loadData();
            formatData();
            printReport();
        }
        abstract void loadData();
        abstract void formatData();
        void printReport() {
            System.out.println("Report complete");
        }
    }
    static class SalesReport extends Report {
        void loadData() {
            System.out.println("Loading sales data");
        }
        void formatData() {
            System.out.println("Formatting sales data");
        }
    }
    public static void main(String[] args) {
        new SalesReport().generate();
    }
}
