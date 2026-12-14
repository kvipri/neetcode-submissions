class Solution {
    public int maxProduct(int[] nums) {
        int n = nums.length, i,res = Integer.MIN_VALUE;
        int maxprod  = Integer.MIN_VALUE, minprod = Integer.MAX_VALUE , prevmin= 1 , prevmax = 1;

        for(i = 0 ; i<n ; i ++){
            maxprod = Math.max(nums[i] ,Math.max( prevmax*nums[i], prevmin*nums[i]));
            minprod = Math.min(nums[i] ,Math.min( prevmax*nums[i], prevmin*nums[i]));
            res = Math.max(maxprod , res);
            prevmax = maxprod;
prevmin = minprod;
        }

        return res;
    }
}
