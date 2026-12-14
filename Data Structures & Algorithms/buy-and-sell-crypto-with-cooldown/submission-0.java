class Solution {
    public int maxProfit(int[] prices) {
        int n =prices.length;
        Integer [][]dp = new Integer[n][2] ;
        return profit(prices ,0 , 1 , dp);
    }

    public int profit(int[] prices , int i , int canbuy , Integer[][] dp){
        int res;
        if(i >= prices.length)return 0;
        if(dp[i][canbuy]!= null) return dp[i][canbuy];
// buying today cause we dont own a stock
        if(canbuy == 1){
//as we r buying future profit - todays price. + next day we will hold/sell
            int buy = - prices[i] + profit(prices , i + 1 , 0 , dp );
//donot buy today but buy tmrw 
            int notbuy = profit(prices , i + 1 , 1, dp);
            res = Math.max(buy , notbuy);
        }
        //sell or hold
        else{
            //sell tday which is add to our profit, move to next day and buy (1)
            int sell = prices[i] + profit(prices , i + 2 , 1, dp);
            //dont sell and hold next time also
            int hold = profit(prices , i+1 , 0 , dp);
            res = Math.max(sell,hold);
        }

        return dp[i][canbuy] = res ;
    }
}
