class Solution {
     private static final int[][] DIRS = {{0,1},{1,0},{0,-1},{-1,0}};
    public int longestIncreasingPath(int[][] matrix) {
        if(matrix.length == 0 || matrix[0].length == 0) return 0;
        int n = matrix.length;
        int m = matrix[0].length;
        Integer dp[][] = new Integer[n][m];
        int max = 0;
        for(int i =0 ;i < n; i++){
            for(int j = 0 ; j< m ; j++){
               max =  Math.max(max , helper(dp , matrix , i , j) );
            }
        }
         return max ;
    }

    public int helper(Integer[][] dp ,int[][] matrix , int i , int j){
        if(dp[i][j]!=null)return dp[i][j];

        int best = 1;
       
       for(int []d:DIRS){
        int ni = i + d[0], nj = j + d[1];

        if(ni >= 0 && nj >=0 && ni < matrix.length && nj < matrix[0].length && matrix[ni][nj] > matrix[i][j]){
            best = Math.max(best ,  1 + helper(dp , matrix , ni , nj));
        }
       }
       return dp[i][j] = best ;

    }
}
