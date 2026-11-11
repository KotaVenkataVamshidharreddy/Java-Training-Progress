// Q3: Practise Map Merge Demo in map.
public class MapMergeDemo {
    public static void main(String[] args) {
        java.util.Map<String, Integer> stock = new java.util.HashMap<>();
        stock.put("pen", 4);
        stock.merge("pen", 3, Integer::sum);
        System.out.println(stock);
    }
}
