class Solution {
    public int[] productExceptSelf(int[] nums) {
        //calculate prefix and suffix products
        int n = nums.length;
        int []res=new int[n];

        res[0] = 1;

        for (int i = 1; i < n; i++) {
            res[i] = res[i - 1] * nums[i - 1];
        }
        //res[1] = 1,res[2]=2,res[3]=8

        int suffix = 1;
        for(int i = n-1; i>=0; i--){
            res[i] = res[i] * suffix;
            suffix = suffix *nums[i];
        }
        /*1 : no prefix and suffix = *2*4*6
2 : 1 prefix and suffix = *4*6
4: 1,2 prefix and suffix = 6
6: 1,2,4 suffix =1

prefix : res[0]=1
prefix of 1: res[0]*nums[1] = 1 =res[1]
          2 : res[1] *nums[2] = 1*2 =2
          3: res[2] *nums[3] =2*4=8
for 1: suffix of(2,4,6) * prefix (1)
res for 6 = suffix of 6 * prefix of 6 = suffix of 6 * prefix prod till 4 =1*8=8
suffix = 6*1;
res for 4=suffix of 4 *prefix till 2 = suffix after 4  * prefix till 2 = 6 *2 = 12
suffix = 4*6 =24
res for 2 = suffix after 2(4,6) * prefix till 2 = 24 * res[1]= * 1 =24
suffix = 2 *24 =48
res for 1 = suffix till 2 * preix of 1 = 48*1=48*/
return res;
    }
}  
