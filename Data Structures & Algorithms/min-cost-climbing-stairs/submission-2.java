class Solution {
    public int minCostClimbingStairs(int[] cost) {
        int n = cost.length ;
        int dp[] = new int[n+1];
        Arrays.fill(dp , -1);

        return helper( dp, cost, n);
    }

    public int helper(int[] dp , int []cost, int i){
        int n = cost.length ;

        if( i == 0 || i == 1){
            return 0;
        }

        if (dp[i] != -1) return dp[i];

        int step1 = cost[ i - 1] + helper( dp ,cost, i-1);
        int step2 = cost[ i - 2] + helper( dp ,cost, i-2);

        dp[i] = Math.min(step1, step2) ;

        return dp[i];
    }
}
