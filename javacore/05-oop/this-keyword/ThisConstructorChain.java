// Demonstrates this keyword with a This Constructor Chain example.
public class ThisConstructorChain {
    private final int width;
    private final int height;
    ThisConstructorChain(int side) {
        this(side, side);
    }
    ThisConstructorChain(int width, int height) {
        this.width = width;
        this.height = height;
    }
    public static void main(String[] args) {
        ThisConstructorChain square = new ThisConstructorChain(4);
        System.out.println(square.width * square.height);
    }
}
