// Demonstrates classes objects with a Movie Class example.
public class MovieClass {
    private final String title;
    private final int releaseYear;
    MovieClass(String title, int releaseYear) {
        this.title = title;
        this.releaseYear = releaseYear;
    }
    void display() {
        System.out.println(title + " (" + releaseYear + ")");
    }
    public static void main(String[] args) {
        new MovieClass("The Java Journey", 2025).display();
    }
}
