class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        Arrays.sort(candidates);
        helper(candidates , 0 , new ArrayList<>() , ans ,target , 0);

        return ans ;
    }

    public void helper(int[] candidates , int i , List<Integer> current, List<List<Integer>>ans, int target , int sum){

         if(sum == target){
            ans.add(new ArrayList<>(current));
            return ;
        }

        if(sum > target  || i == candidates.length){
            return ;
        }

       
        //take nums[i]
        current.add(candidates[i]);
        helper(candidates , i + 1 , current,ans,target , sum + candidates[i]);

        //backtrack: remove nums[i]
        current.remove(current.size() - 1);

        //skip duplicates
        int next = i + 1;

        while(next < candidates.length && candidates[next] == candidates[i]){
            next ++ ;
        }

        //not take nums[i]
        helper(candidates , next , current,ans,target, sum);
    }
}
