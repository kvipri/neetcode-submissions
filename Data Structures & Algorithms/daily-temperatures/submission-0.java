class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        Stack<Integer> stack = new Stack<>();
        int res[]= new int[temperatures.length];
        int c=0;
        for(int i =0 ; i < temperatures.length; i ++){
            while(!stack.isEmpty() &&  temperatures[stack.peek()] < temperatures[i] ){
                int previndex = stack.pop();
                res[previndex] = i - previndex;
            }
            stack.push(i);
          
        }
        return res;
    }
}
