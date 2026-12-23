class MinStack {
	
	private Stack<Integer> stack;
	private Stack<Integer> record; 

    public MinStack() {
     	stack =  new Stack<>();
	record = new Stack<>();
    }
    
    public void push(int val) {
       	stack.push(val);
	int minValue = val;
	if (!record.isEmpty()) {
	 minValue = Math.min(record.peek(), val);
	}
	record.push(minValue);
    }
    
    public void pop() {
        stack.pop();
	record.pop();
    }
    
    public int top() {
	return stack.peek();
    }
    
    public int getMin() {
	return record.peek();
    }
}