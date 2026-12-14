class Solution {
    public int majorityElement(int[] nums) {
        int n = nums.length;
        Arrays.sort(nums);
        int c = 1;

        for(int i = 1; i < n ; i ++){
            if(nums[i] == nums[i-1]){
                c ++;
            }else{
                c = 1;
            }
            if(c > n/2){
                    return nums[i];
            }
        }
        return nums[0];
    }
}