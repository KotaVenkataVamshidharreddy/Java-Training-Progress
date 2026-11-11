public class NormalizeNameMethod {
    static String normalizeName(String name) {
        String cleanedName = name.trim().replaceAll("\\s+", " ").toLowerCase();
        String[] words = cleanedName.split(" ");
        StringBuilder result = new StringBuilder();
        for (String word : words) {
            {
                if (!word.isEmpty()) {
                    result.append(Character.toUpperCase(word.charAt(0)));
                }
                result.append(word.substring(1)).append(" ");
            }
        }
        return result.toString().trim();
    }
    public static void main(String[] args) {
        System.out.println(normalizeName("  aNita   kumar "));
    }
}
