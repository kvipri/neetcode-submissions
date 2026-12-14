class MinStack {

   Stack<Integer> stack;
    Stack<Integer> minstack;

    public MinStack() {
        stack = new Stack<>();
        minstack = new Stack<>();
    }
    
    public void push(int val) {
            
            if(minstack.isEmpty() || val <= minstack.peek()){
                minstack.push(val);
            }
            stack.push(val);
    }
    
    public void pop() {
        if( !stack.isEmpty() && stack.peek().equals( minstack.peek()))
            minstack.pop();
        stack.pop();
    }
    
    public int top() {
        return stack.peek();
        
    }
    
    public int getMin() {
        if(!minstack.isEmpty()){
        return minstack.peek();
        }
        return -1;
    }
}
