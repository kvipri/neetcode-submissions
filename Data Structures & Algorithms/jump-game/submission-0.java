class Solution {
    public boolean canJump(int[] nums) {
        int max = 0;
        
        for(int i =0 ;i < nums.length ; i++){
            //current index > farthest index we can reach
            //i <= max, curr index is reachable
            if( i > max) return false;
            max = Math.max(max , i + nums[i]);

            if(max >= nums.length - 1){
                return true;
            }
        }
        return true;
    }
}
