public class IsPalindromeMethod {
    static boolean isPalindrome(String text) {
        String normalized = text.replaceAll("\\s+", "").toLowerCase();
        String reversed = new StringBuilder(normalized).reverse().toString();
        return normalized.equals(reversed);
    }
    public static void main(String[] args) {
        System.out.println(isPalindrome("Never odd or even"));
    }
}
