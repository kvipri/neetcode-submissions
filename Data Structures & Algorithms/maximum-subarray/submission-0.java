class Solution {
    public int maxSubArray(int[] nums) {
        int n = nums.length;
        int max = nums[0];
        int s = 0;
        int i ;

        for(i = 0 ;i< n ;i++){
            s = s + nums[i];
            max = Math.max(s, max);

            if(s < 0){
                s = 0;
            }
        }
        return max;
    }
}
