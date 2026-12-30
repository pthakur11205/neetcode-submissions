class MinStack {

    private Stack<Integer> stack;
    private Stack<Integer> minStack;

    public MinStack() {
        stack = new Stack<>();
        minStack = new Stack<>();
    }
    
    public void push(int val) {
        stack.push(val);
        if(minStack.isEmpty()) {
            minStack.push(val);
        } else {
            int top = minStack.peek();
            if(top>val) {
                minStack.push(val);
            } else {
                minStack.push(top);
            }
        }
        
        
    }
    
    public void pop() {
        if(!minStack.isEmpty()) minStack.pop();
        if(!stack.isEmpty()) stack.pop();
    }
    
    public int top() {
        if(stack.isEmpty()) return Integer.MIN_VALUE;
        return stack.peek();
    }
    
    public int getMin() {
        if(minStack.isEmpty()) return Integer.MIN_VALUE;
        return minStack.peek();
    }
}
