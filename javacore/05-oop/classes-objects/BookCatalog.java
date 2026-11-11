// Demonstrates classes objects with a Book Catalog example.
public class BookCatalog {
    private final String title;
    private final String author;
    BookCatalog(String title, String author) {
        this.title = title;
        this.author = author;
    }
    void printBook() {
        System.out.println(title + " by " + author);
    }
    public static void main(String[] args) {
        new BookCatalog("Java Basics", "R. Kumar").printBook();
    }
}
