// Q8: Practise Remove By Condition in list.
public class RemoveByCondition {
    public static void main(String[] args) {
        java.util.List<Integer> nums = new java.util.ArrayList<>(java.util.List.of(1, 2, 3, 4));
        nums.removeIf(n->n%2==0);
        System.out.println(nums);
    }
}
