// Q2: Check whether a phrase is a palindrome, ignoring spaces and case.
public class PalindromeCheck {
    public static void main(String[] args) {
        String phrase = "Never odd or even";
        String clean = phrase.replaceAll("\\s+", "").toLowerCase();
        String reversed = new StringBuilder(clean).reverse().toString();
        System.out.println(phrase + " -> " + clean.equals(reversed));
    }
}
