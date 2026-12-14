class Solution {
    public boolean canPartition(int[] nums) {
        int sum = 0;
        for (int num : nums) {
            sum += num;
        }
        if(sum % 2!= 0)return false;
        int target = sum/2 ;
        Boolean[][] memo = new Boolean[nums.length][target + 1];
        return helper(0, target , nums, memo);
    }

    public boolean helper(int ind ,int target , int[] nums,Boolean[][] memo){
        if(target == 0){
            return true;
        }
        if(ind == nums.length){
            return false;
        }

        if (memo[ind][target] != null)
            return memo[ind][target];


boolean take = false;
       
       if(nums[ind] <= target){
            take =  helper( ind + 1 , target - nums[ind] , nums , memo);
       }
           boolean nottake = helper( ind + 1 , target , nums, memo);
           return memo[ind][target] = take||nottake;

           
    }
}
