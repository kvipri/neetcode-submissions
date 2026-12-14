class Solution {
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        List<List<Integer>> ans = new ArrayList<>();

        helper(nums , target , 0, new ArrayList<>() , ans, 0);

        return ans ; 
    }

    public void helper( int[] nums , int target , int i ,List<Integer> current , List<List<Integer>> ans, int sum){

        if(sum > target || i == nums.length){
            return;
        }
        if(sum == target){
            ans.add(new ArrayList(current));
            return;
        }

        //take nums[i]
        current.add(nums[i]);
        helper(nums, target, i , current , ans , sum + nums[i]) ;

        //backtrack: remove nums[i]
        current.remove(current.size() - 1);

        //not take nums[i]
        helper(nums,target, i+1 , current, ans , sum);
    }
}
