class Solution {
    public int majorityElement(int[] nums) {
        int n = nums.length;
        int maxele = 0;
        int c = 0;

        for(int i = 0; i < n ; i ++){
            if(c == 0){
                maxele = nums[i];
            }
            if(nums[i] == maxele){
                c ++;
            }else{
                c --;
            }
        }
        return maxele;
    }
}