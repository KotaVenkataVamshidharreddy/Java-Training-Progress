// Q1: Compare public, protected, package-private, and private access within a class.
public class AccessDemo {
    public String visible = "public";
    protected String family = "protected";
    String packageOnly = "package-private";
    private String secret = "private";
    public String readSecret() {
        return secret;
    }
    public static void main(String[] args) {
        AccessDemo demo = new AccessDemo();
        System.out.println(demo.visible + ", " + demo.family + ", " + demo.packageOnly + ", " + demo.readSecret());
    }
}
