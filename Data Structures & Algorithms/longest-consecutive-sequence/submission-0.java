class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> set = new HashSet<>();
        int c,x,max= 0;
        for(int num: nums){
            set.add(num);
        }

        for(int num : nums){
            c= 1;
            if(!set.contains(num - 1)){
                
                x= num + 1;
                while(set.contains(x)){
                    c= c+1;
                    x= x + 1;
                }
            }
            max= Math.max(max,c);
        }

        return max;
    }
}
