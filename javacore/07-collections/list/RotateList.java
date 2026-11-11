// Q7: Practise Rotate List in list.
public class RotateList {
    public static void main(String[] args) {
        java.util.List<Integer> nums = new java.util.ArrayList<>(java.util.List.of(1, 2, 3, 4, 5));
        java.util.Collections.rotate(nums, 2);
        System.out.println(nums);
    }
}
