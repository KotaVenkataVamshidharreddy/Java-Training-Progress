import java.util.*;
public class MajorityElement {
    public static void main(String[] args) {

        int[] values = {7, 4, 7, 2, 9, 8};

        int max = Arrays.stream(values).max().getAsInt();

        System.out.println("Maximum = " + max);
    }
}