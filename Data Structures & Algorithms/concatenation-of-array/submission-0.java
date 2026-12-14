class Solution {
    public int[] getConcatenation(int[] nums) {
        int[] a = new int[2*nums.length];
        int n = nums.length;
        int k =0;
        for(int i : nums){
            a[k] = i;
            a[n] = i;
            if(k == nums.length -1) return a;
            else{
                k++;n++;
            }

        }
        return new int[]{};
    }
}