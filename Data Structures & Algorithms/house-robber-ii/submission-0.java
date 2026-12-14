class Solution {
    public int rob(int[] nums) {
        int n = nums.length ;
        if(n==1) return nums[0];

        return Math.max(helper(nums, 0 , n - 2) , helper(nums , 1 , n -1));
    }

    public int helper(int []nums , int start , int end){
        int prevNotRobbed = 0;
        // prevRobbed: max money when previous house is robbed
        int prevRobbed = 0;
        
       for (int i = start; i <= end; i++){
    // take current and prev shouldnt be robbed
           int take = nums[i] + prevNotRobbed ;

// dont take current .so calc max (by robbing/not robbing)
           int notTake = Math.max(prevNotRobbed , prevRobbed); 

            prevNotRobbed = notTake ;
            prevRobbed = take ;
        }
        // Return the maximum of robbing or not robbing the last house
        return Math.max(prevNotRobbed, prevRobbed);
    }
}
