// Q2: Practise Phone Directory in map.
public class PhoneDirectory {
    public static void main(String[] args) {
        java.util.Map<String, String> phone = new java.util.HashMap<>();
        phone.put("Asha", "555-0101");
        phone.put("Dev", "555-0102");
        System.out.println(phone.getOrDefault("Mina", "Not found"));
    }
}
