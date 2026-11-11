// Q2: Access inherited protected and public members from a subclass.
class BaseProfile {
    protected String name = "Arun";
    public String role = "Learner";
    private String pin = "hidden";
}
public class AccessSubclass extends BaseProfile {
    void print() {
        System.out.println(name + " is a " + role);
    }
    public static void main(String[] args) {
        new AccessSubclass().print();
    }
}
