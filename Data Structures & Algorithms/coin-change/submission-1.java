class Solution {
    public int coinChange(int[] coins, int amount) {
        int memo[] = new int[amount + 1];
        Arrays.fill(memo, -1);
        int min = solve(coins, amount,memo);
        return min == Integer.MAX_VALUE? -1: min;

    }

    public int solve(int[] coins , int amount,int[] memo){
        if(amount == 0) return 0;
        if(amount < 0) return Integer.MAX_VALUE;

        if(memo[amount]!= -1) return memo[amount];

        int min = Integer.MAX_VALUE;
        for(int i=0;i< coins.length ; i ++){
            int curr = solve(coins, amount - coins[i],memo);

            if(curr != Integer.MAX_VALUE){
                min = Math.min( min , curr + 1);
            }
        }
        return memo[amount] = min  ;
    }
}
