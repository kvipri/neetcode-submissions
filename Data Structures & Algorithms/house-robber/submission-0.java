class Solution {
    public int rob(int[] nums) {
        int n = nums.length ;

        int[] dp = new int[n + 1];
        Arrays.fill(dp , -1);

        return helper(dp , nums , n);
    }

    public int helper(int[] dp , int[] nums , int i){

        if (i == 0) return 0;
        if (i == 1) return nums[0];

        if(dp[i]!= -1){
            return dp[i];
        }

        //rob current house skip previous house 
        int adj1 = nums[i-1]  + helper(dp , nums , i - 2);
        //Skipping the current house means considering the first i-1 houses
        int adj2 =  helper(dp , nums , i - 1);

        dp[i] = Math.max(adj1, adj2);

        return dp[i] ;
    }
}
