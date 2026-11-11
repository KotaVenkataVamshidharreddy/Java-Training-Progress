// Q2: Model a book with fields and a method that prints a readable summary.
public class Book {
    String title, author;
    double price;
    void printSummary() {
        System.out.printf("%s by %s — ₹%.2f%n", title, author, price);
    }
    public static void main(String[] args) {
        Book book = new Book();
        book.title = "Effective Java";
        book.author = "Joshua Bloch";
        book.price = 650;
        book.printSummary();
    }
}
