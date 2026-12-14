class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        int i ,j,n=nums.length,sum =0;

List<List<Integer>> ans = new ArrayList<>();
Set<List<Integer>> triplets = new HashSet<>(); //to prevent dup lists

        for(i=0;i<n-2;i++){
            Set<Integer> set = new HashSet<>();
            for(j=i+1;j<n;j++){
                sum = -(nums[i] +nums[j]);
                if(set.contains(sum)){
                    List<Integer> list = Arrays.asList(nums[i],nums[j],sum);
                    Collections.sort(list);

                    if(triplets.add(list)){
                        ans.add(list);
                    }
                }
                set.add(nums[j]);
            }
            
        }
        return ans;
    }
}
