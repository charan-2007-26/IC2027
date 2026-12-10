package Section_D;
public class MatrixTranspose {
    public static void main(String[] args) {
        // 1. Create the original 2x3 matrix (2 rows, 3 columns)
        int[][] original = {
            {1, 2, 3},
            {4, 5, 6}
        };

        // 2. Find the number of rows and columns
        int rows = original.length;       // 2
        int cols = original[0].length;    // 3

        // 3. Create the transpose matrix with swapped sizes (3 rows, 2 columns)
        int[][] transpose = new int[cols][rows];

        // 4. Loop through each row and column to swap elements
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                transpose[j][i] = original[i][j];
            }
        }

        // 5. Print the transposed matrix
        System.out.println("Transposed Matrix:");
        for (int i = 0; i < cols; i++) {
            for (int j = 0; j < rows; j++) {
                System.out.print(transpose[i][j] + " ");
            }
            System.out.println(); // Move to the next line after each row
        }
    }
}
