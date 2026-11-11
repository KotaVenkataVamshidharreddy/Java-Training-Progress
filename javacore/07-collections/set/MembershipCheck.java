// Q4: Practise Membership Check in set.
public class MembershipCheck {
    public static void main(String[] args) {
        java.util.Set<String> names = new java.util.HashSet<>(java.util.List.of("Asha", "Mina"));
        System.out.println(names.contains("Mina"));
    }
}
