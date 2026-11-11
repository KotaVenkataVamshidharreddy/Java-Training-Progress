// Q1: Add two 2x2 matrices.
import java.util.Arrays;
public class MatrixAdd {
    public static void main(String[] args) {
        int[][] a = {{1, 2}, {3, 4}}, 
        b = {{5, 6}, {7, 8}}, 
        sum = new int[2][2];
        for (int r = 0; r < 2; r++) for (int c = 0; c < 2; c++) sum[r][c] = a[r][c] + b[r][c];
        for (int[] row : sum) System.out.println(Arrays.toString(row));
    }
}
