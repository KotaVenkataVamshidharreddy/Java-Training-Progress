// Demonstrates access modifiers with a Private Access example.
public class PrivateAccess {
    private String pin = "2468";
    public String getMaskedPin() {
        return "****";
    }
    public static void main(String[] args) {
        PrivateAccess account = new PrivateAccess();
        System.out.println(account.getMaskedPin());
    }
}
