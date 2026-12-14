class Solution {
    public void setZeroes(int[][] matrix) {
        int m = matrix.length;
        int n = matrix[0].length;
        int col0 = 1; // Tracks if the first column should be set to 0

        // Step 1: Scan the matrix and mark flags on the 1st row and 1st col
        for (int i = 0; i < m; i++) {
            // Check if the 0th column itself contains any original 0
            if (matrix[i][0] == 0) {
                col0 = 0;
            }
            // Scan the rest of the columns in the current row
            for (int j = 1; j < n; j++) {
                if (matrix[i][j] == 0) {
                    matrix[i][0] = 0; // Mark row indicator
                    matrix[0][j] = 0; // Mark column indicator
                }
            }
        }

        // Step 2: Traverse backwards from the bottom-right corner to fill cells
        // We move backwards so we don't overwrite our marker states prematurely
        for (int i = m - 1; i >= 0; i--) {
            for (int j = n - 1; j >= 1; j--) {
                if (matrix[i][0] == 0 || matrix[0][j] == 0) {
                    matrix[i][j] = 0;
                }
            }
            // Step 3: Update the 0th column based on our tracking variable
            if (col0 == 0) {
                matrix[i][0] = 0;
            }
        }
    }
}