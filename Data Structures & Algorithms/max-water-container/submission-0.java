class Solution {
    public int maxArea(int[] heights) {
        int maxi = 0;
        int n = heights.length;
        int left =0,right=n-1;

        while(left <= right){
        maxi = Math.max(maxi,Math.min(heights[left],heights[right])*(right -left));

        if(heights[left] < heights[right] ){
            left ++;
        }else{
            right --;
        }
        }
        return maxi;
    }
}
