// Q2: Call one constructor from another with this().
public class ThisChaining {
    int width, height;
    ThisChaining(int side) {
        this(side, side);
    }
    ThisChaining(int width, int height) {
        this.width = width;
        this.height = height;
    }
    public static void main(String[] args) {
        ThisChaining square = new ThisChaining(4), rectangle = new ThisChaining(4, 7);
        System.out.println(square.width * square.height + ", " + rectangle.width * rectangle.height);
    }
}
