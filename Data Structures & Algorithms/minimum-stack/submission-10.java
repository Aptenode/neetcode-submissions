class MinStack {
    private Stack<Integer> storage;
    private Stack<Integer> minimum;

    public MinStack() {
        storage = new Stack<>();
        minimum = new Stack<>();
    }
    
    public void push(int val) {
	storage.push(val);
	int minValue = val;
	if (!minimum.isEmpty()) {
		minValue = Math.min(minValue, minimum.peek());
	}
    	minimum.push(minValue);
    }
    
    public void pop() {
	storage.pop();
	minimum.pop();
    }
    
    public int top() {
	return storage.peek();
    }
    
    public int getMin() {
	return minimum.peek();
    }
}