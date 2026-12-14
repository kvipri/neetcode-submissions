class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        
        helper( nums , 0 , new ArrayList<>() , ans) ;

        return ans ;

    }

    public void helper(int[] nums , int i, List<Integer> current , List<List<Integer>> ans){

        if(i == nums.length ){
            ans.add(new ArrayList<>(current)) ;
            return ;
        }

        //take nums[i]
        current.add(nums[i]);
        helper(nums , i+1, current, ans);

        //backtrack : remove nums[i]
        current.remove(current.size() - 1);
        
        //not take nums[i]
        helper(nums, i+1 , current , ans);
    }
}
