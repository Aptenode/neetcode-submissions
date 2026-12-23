class Solution {

/*

"1","2","+","3","*","4","-"]
                     ^

[4]

time:O(n)
space: O(n)

*/


/*


"1","2","+","3","*","4","-"]
                         ^

[5]
*/


public int evalRPN(String[] tokens) {

	Stack<Integer> stack = new Stack<>();

	for(String token: tokens) {
		if("+".equals(token)) {
			int num1 = stack.pop();
			int num2 = stack.pop();
			stack.add(num1 + num2);
		} else if("-".equals(token)) {
			int num1 = stack.pop();
			int num2 = stack.pop();
			stack.add(num2 - num1);
		} else if("*".equals(token)) {
			int num1 = stack.pop();
			int num2 = stack.pop();
			stack.add(num1 * num2);
		} else if("/".equals(token)) {
			int num1 = stack.pop();
			int num2 = stack.pop();
			stack.add(num2 / num1);
		} else {
			int num = Integer.parseInt(token);
			stack.add(num);
		}

	}

	return stack.peek();
}
}
