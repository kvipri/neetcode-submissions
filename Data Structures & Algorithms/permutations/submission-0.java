class Solution {
    public List<List<Integer>> permute(int[] nums) {

        List<List<Integer>> ans = new ArrayList<>();
        helper(nums, ans, new ArrayList<>(), new boolean[nums.length]);

        return ans ;
    }

    public void helper(int[] nums,List<List<Integer>> ans, List<Integer> current, boolean seen[]){

        if(current.size() == nums.length){
            ans.add(new ArrayList<>(current));
            return;
        }

        for(int i=0;i< nums.length ; i++){
            if(seen[i]){
                continue ;
            }
                seen[i] = true;
                current.add(nums[i]);

                helper(nums, ans , current,seen);

                current.remove(current.size()-1);
                seen[i] = false;
        }
            
    }
}
