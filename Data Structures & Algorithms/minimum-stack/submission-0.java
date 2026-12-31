class MinStack {

    private Deque<Integer> stack = new ArrayDeque<>();
    private Deque<Integer> minStack = new ArrayDeque<>();

    public MinStack() {
        
    }
    
    public void push(int val) {
        stack.push(val);
        if(minStack.isEmpty()){
            minStack.push(val);
        }
        else{
                if(stack.peek() <= minStack.peek()){
                minStack.push(val);
        }
        }

    }
    
    public void pop() {
        int out = stack.pop();
        if(out == minStack.peek()){
            minStack.pop();
        }
    }
    
    public int top() {
        return stack.peek();

    }
    
    public int getMin() {

        return minStack.peek();
        
    }
}
