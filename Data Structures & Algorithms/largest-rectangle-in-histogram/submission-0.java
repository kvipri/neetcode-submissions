class Solution {
    int maxArea = 0;
    public int largestRectangleArea(int[] heights) {
        Stack<Integer> stack  = new Stack<>();
        int pse, nse;
        int area = 1;
        stack.push(0);
        
        for(int i =0;i < heights.length; i++){

           while(!stack.isEmpty() &&  heights[i] < heights[stack.peek()]){
                int poppedIndex = stack.pop();
                int height = heights[poppedIndex];
                int width = stack.isEmpty() ? i : i - stack.peek() - 1;
               
                area = height*width;
                maxArea = Math.max(maxArea , area);
            }
            stack.push(i); 
        }

        while(!stack.isEmpty()){
            int poppedIndex = stack.pop();
            int height = heights[poppedIndex];
            int width = stack.isEmpty()? heights.length : heights.length - stack.peek() - 1;
             area = height * width ;
            maxArea = Math.max(maxArea, area);
        }

        return maxArea;
    }
}
