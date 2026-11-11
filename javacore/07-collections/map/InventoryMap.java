// Q7: Practise Inventory Map in map.
public class InventoryMap {
    public static void main(String[] args) {
        java.util.Map<String, Integer> stock = new java.util.HashMap<>();
        stock.put("book", 4);
        stock.put("pen", 12);
        stock.entrySet().removeIf(e->e.getValue()<5);
        System.out.println(stock);
    }
}
