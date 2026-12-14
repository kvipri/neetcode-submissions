class Solution {
    public int maxProfit(int[] prices) {
        int n =prices.length;
        int maxprofit = 0;
        int mini = prices[0];

        for(int i = 0; i < n;i++){
           int profit = prices[i] - mini;
            maxprofit = Math.max(maxprofit, profit);
            mini = Math.min(mini,prices[i]);
        }

        return maxprofit;
    }
}
