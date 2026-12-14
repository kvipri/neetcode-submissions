class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        List<List<Integer>>ans = new ArrayList<>();
        Arrays.sort(nums);
        helper(nums,ans, 0, new ArrayList());
        return ans;
    }

    public void helper(int[] nums ,List<List<Integer>>ans, int i, List<Integer> current ){

        if(i == nums.length){
            ans.add(new ArrayList<>(current));
            return;
        }

      
            current.add(nums[i]);
            helper(nums,ans,i + 1, current);
           

            int next = i + 1;

            while(next < nums.length && nums[next] == nums[i]){
            next ++ ;
        }
            current.remove(current.size() - 1);
            helper(nums , ans,next,current);
           
        }
    }
