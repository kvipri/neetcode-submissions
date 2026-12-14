class Solution {
    public int jump(int[] nums) {
        //min jumps, end of current jump reachable range, farthest index reachable from current range
        int jumps = 0, currentEnd =0, farthestEnd =0;
        for(int i = 0; i < nums.length -1 ; i++){
                farthestEnd = Math.max(farthestEnd , i + nums[i]);
                if(i == currentEnd){
                    jumps ++;
                    currentEnd = farthestEnd;
                }
        }
        return jumps;
            
        }
    }
