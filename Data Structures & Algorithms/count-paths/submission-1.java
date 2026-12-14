class Solution {
    public int uniquePaths(int m, int n) {
        int dp[][] = new int[m+1][n+1];
        for(int [] d: dp)
        Arrays.fill(d , -1);
        return path(dp, 0,0, m , n);
    }

    public int path(int dp[][] , int row , int col , int m , int n){
        if(row == m-1 && col == n-1) return 1;
        if (row >= m || col >= n) return 0;
        if(dp[row][col]!= -1)return dp[row][col];
        
        int down = path(dp, row + 1, col, m , n);
        int right = path(dp , row , col + 1 , m ,n );  
        dp[row][col] = right + down ;  
       

       return dp[row][col];
    }
}
