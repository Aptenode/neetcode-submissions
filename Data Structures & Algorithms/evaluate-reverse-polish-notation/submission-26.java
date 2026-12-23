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
        switch(token) {
            case("+"):
                stack.add(stack.pop() + stack.pop());
                break;
            case("-"):
                int num1Sub = stack.pop();
                int num2Sub = stack.pop();
                stack.add(num2Sub - num1Sub);
                break;
            case("*"):
                stack.add(stack.pop() * stack.pop());
                break;
            case("/"):
                int num1Div = stack.pop();
                int num2Div = stack.pop();
                stack.add(num2Div / num1Div);                
                break;
            default:
                int num = Integer.parseInt(token);
                stack.add(num);
                break;
        }
		

	}

	return stack.peek();
}
}
