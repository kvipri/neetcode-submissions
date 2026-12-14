class Solution {
    /* 00 01 02    00 10 20  1 4 7  
       10 11 12    01 11 21  2 5 8  ---> swap boundaries
       20 21 22    02 12 22  3 6 9   */
    public void rotate(int[][] matrix) {
        int i , j;
        for(i =0 ; i< matrix.length ; i ++){
            for(j = i + 1 ; j < matrix.length ; j ++){
                int temp = matrix[i][j];
                matrix[i][j] = matrix[j][i];
                matrix[j][i] = temp ;
            }
        }

         // Step 2: Reverse each row
        for ( i = 0; i < matrix.length; i++) {
            int left = 0, right = matrix.length - 1;

            while (left < right) {
                int temp = matrix[i][left];
                matrix[i][left] = matrix[i][right];
                matrix[i][right] = temp;

                left++;
                right--;
            }
        }

    }
}
