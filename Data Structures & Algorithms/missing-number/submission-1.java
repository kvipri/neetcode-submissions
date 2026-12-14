class Solution {
    public int missingNumber(int[] nums) {
        int n = nums.length ;
        int xor_1 = 0,xor_2 = 0;

        for(int i = 0; i < n ; i ++){
            xor_1 = xor_1 ^ nums[i];
            xor_2 = xor_2 ^ i ;
        }
        xor_1 = xor_1 ^ xor_2 ^ n;

        return xor_1;
    }
}
