class MinStack {
    private Stack<Integer> stack;
    private Stack<Integer> counter;

    public MinStack() {
	stack = new Stack<>();
	counter = new Stack<>();
    }
    
    public void push(int val) {
       stack.push(val);
	int minValue = val;
       if (!counter.isEmpty()) {
          minValue = Math.min(counter.peek(), val);
       } 
       counter.push(minValue);
    }
    
    public void pop() {
        stack.pop();
	counter.pop();
    }
    
    public int top() {
	return stack.peek();
    }
    
    public int getMin() {
    	return counter.peek();
    }
}
