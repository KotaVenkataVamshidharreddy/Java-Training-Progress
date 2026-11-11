// Q1: Practise Unique Emails in set.
public class UniqueEmails {
    public static void main(String[] args) {
        java.util.Set<String> emails = new java.util.LinkedHashSet<>(java.util.List.of("a@x.com", "b@x.com", "a@x.com"));
        System.out.println(emails);
    }
}
