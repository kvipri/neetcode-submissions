class Solution {
    public int maxCoins(int[] nums) {
        int n = nums.length ;
        //addding boundary balloons with value 1
        int a[] = new int[n+2];
        a[0] = 1 ;
        a[n+1] = 1 ;

        for(int i = 0 ; i < n ; i ++){
            a[i + 1] = nums[i];
        }
        
        Integer[][] dp = new Integer[n+2][n + 2];
        return helper(dp , a , 1, n);
    }

    public int helper(Integer[][] dp , int[] nums , int i , int j){
        if(i > j ) return 0;
         if (dp[i][j] != null) {
            return dp[i][j];
        }

        int max = 0;

        for(int ind = i ; ind <= j ; ind ++){
            int coins = nums[i-1] * nums[ind] * nums[j+1] 
                        + helper(dp , nums , i , ind - 1)
                        + helper(dp , nums , ind + 1 , j );
            max = Math.max(max , coins);
        }
        return dp[i][j] = max ;
    }
}
