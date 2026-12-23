class Solution {
public int evalRPN(String[] tokens) {
	if (tokens.length < 2) {
		return Integer.valueOf(tokens[0]);
	}

	Stack<Integer> stack = new Stack<>();
	
	// "1","2","+","3","*","4","-"
	// 5

	for (String element: tokens) {

		if (element.equals("+")) {
			stack.push(stack.pop() + stack.pop());
		} else if (element.equals("-")) {
			int num2 = stack.pop();
			int num1 = stack.pop();
			stack.push(num1 - num2);
		} else if (element.equals("/")) {
			int num2 = stack.pop();
			int num1 = stack.pop();
			stack.push(num1 / num2);
		} else if (element.equals("*")) {
			stack.push(stack.pop() * stack.pop());
		} else {
			stack.push(Integer.valueOf(element));
		}
	}
	return stack.peek();
}
}