class MinStack {

private Stack<Integer> stack;
private Stack<Integer> minValue;

//1, 2, 0
//      ^
//12
//11
public MinStack() {
	stack = new Stack<>();
	minValue = new Stack<>();
}

public void push(int val) {
	int currentMin = val;
	if (minValue != null && minValue.size() > 0) {
		currentMin = Math.min(minValue.peek(), val);
	}	
	minValue.push(currentMin);
	stack.push(val);
}

public void pop() {
	minValue.pop();
	stack.pop();
}

public int top() {
	return stack.peek();
}

public int getMin() {
	return minValue.peek();
}

}
