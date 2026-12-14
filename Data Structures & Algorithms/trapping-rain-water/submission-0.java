class Solution {
    public int trap(int[] height) {
        int n = height.length;
        int l = 0,r = n - 1;
        int i,j,leftmax = 0,rightmax = 0,total = 0;
        while( l < r ){
            if(height[l] <= height[r]){
            if(leftmax > height[l]){
                total = total + leftmax - height[l];
            }else{
                leftmax = height[l];
            }
            l = l+1;
            }else{
                if(rightmax > height[r]){
                    total = total + rightmax - height[r];
                }else{
                    rightmax = height[r];
                }
                r = r - 1;
            }
    }
    return total;
        }
}

