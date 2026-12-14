class Solution {
    public int change(int amount, int[] coins) {
        int n = coins.length ;
        Integer[][] dp = new Integer[n][amount + 1] ;
        return helper(dp,coins,amount,0);
    }

    public int helper(Integer[][] dp ,int[]coins, int amount , int ind){
        if(amount == 0) return 1;
        if(ind == coins.length) return 0;
        if(dp[ind][amount]!= null)return dp[ind][amount];

            //take current coin only if it is less than amt
            int take = 0;
            if(coins[ind]<= amount){
             take = helper(dp, coins,amount - coins[ind], ind );
            }
            int nt = helper(dp, coins, amount, ind + 1);
            dp[ind][amount] = take + nt ;
        return dp[ind][amount];
    }
}
