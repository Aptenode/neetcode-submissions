class Solution {

/*

time: O(n), where n is the number of element of the input, so i'm going to process only one time each element of the input.
space: O(n), we are going to use a stack, to store each element of the input and at terme the result of an operation

*/


/*
"1","2","+","3","*","4","-"
                     ^
[5] 

*/

public int evalRPN(String[] tokens) {
	Stack<Integer> stack = new Stack<>();


	for(String token : tokens) {
		if(token.equals("+")) {
			stack.push(stack.pop() + stack.pop());
		} else if(token.equals("*")) {
			stack.push(stack.pop() * stack.pop());
		} else if(token.equals("-")) {
			int num1 = stack.pop();
			int num2 = stack.pop();
			stack.push(num2 - num1);
		} else if(token.equals("/")) {
			int num1 = stack.pop();
			int num2 = stack.pop();
			stack.push(num2 / num1);
		} else {
			stack.push(Integer.valueOf(token));
		}
	}

	return stack.pop();
}
}