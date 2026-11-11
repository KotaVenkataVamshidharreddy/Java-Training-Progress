public class ClampMethod {
    static int clamp(int value, int minimum, int maximum) {
        if (minimum > maximum) {
            throw new IllegalArgumentException("Minimum cannot exceed maximum.");
        }
        return Math.max(minimum, Math.min(value, maximum));
    }
    public static void main(String[] args) {
        System.out.println(clamp(120, 0, 100));
        System.out.println(clamp(-5, 0, 100));
    }
}
