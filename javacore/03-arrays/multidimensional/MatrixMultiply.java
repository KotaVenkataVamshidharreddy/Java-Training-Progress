// Practice 4: Matrix Multiply: MatrixMultiply a small example for multidimensional practice.

public class MatrixMultiply {
    public static void main(String[] args) {

        int[][] a = {
            {1, 2},
            {3, 4}
        };

        int[][] b = {
            {5, 6},
            {7, 8}
        };

        int rows = a.length;
        int cols = b[0].length;

        int[][] result = new int[rows][cols];

        for (int i = 0; i < rows; i++) {

            for (int j = 0; j < cols; j++) {

                for (int k = 0; k < b.length; k++) {

                    result[i][j] += a[i][k] * b[k][j];

                }
            }
        }

        System.out.println("Matrix Multiplication:");

        for (int i = 0; i < rows; i++) {

            for (int j = 0; j < cols; j++) {
                System.out.print(result[i][j] + " ");
            }

            System.out.println();
        }
    }
}
