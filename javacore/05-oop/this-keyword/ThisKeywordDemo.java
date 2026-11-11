// Q1: Use this to distinguish fields from parameters.
public class ThisKeywordDemo {
    String name;
    ThisKeywordDemo(String name) {
        this.name = name;
    }
    public static void main(String[] args) {
        System.out.println(new ThisKeywordDemo("Maya").name);
    }
}
