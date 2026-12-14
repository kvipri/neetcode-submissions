class Solution {
    public int findTargetSumWays(int[] nums, int target) {
        int n = nums.length ;
        int sum = 0;

        for (int num : nums) {
            sum += num;
        }

        if (Math.abs(target) > sum) return 0;

        Integer [][]dp = new Integer[n][2 *sum +1];
        return helper(dp, nums, 0, target, sum );
    }

    public int helper(Integer[][]dp , int[] nums, int ind, int target, int sum){
        if (Math.abs(target) > sum) return 0;
        
        if(ind == nums.length){
            return target == 0 ? 1 : 0;
        }
        if(dp[ind][target + sum]!=null)return dp[ind][target + sum ];
        
        //add
        int add =  helper(dp , nums , ind +1 , target - nums[ind], sum);
        int sub = helper(dp, nums, ind +1 , target + nums[ind], sum) ;
        dp[ind][target + sum] = add + sub;

        return dp[ind][target + sum];

    }
}
