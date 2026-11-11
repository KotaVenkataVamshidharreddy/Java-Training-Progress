// Q5: Practise Inventory Collection in collection-practice.
public class InventoryCollection {
    public static void main(String[] args) {
        java.util.Map<String, Integer> stock = new java.util.HashMap<>();
        stock.put("notebook", 8);
        stock.put("pen", 2);
        stock.entrySet().removeIf(e->e.getValue()<5);
        System.out.println(stock);
    }
}
