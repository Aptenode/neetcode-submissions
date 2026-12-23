class Solution {
public int evalRPN(String[] tokens) {
    Stack<Integer> stack = new Stack();

    for (String element: tokens) {
        if (element.equals("+")) {
            stack.push(stack.pop() + stack.pop());
        } else if (element.equals("-")) {
            int num1 = stack.pop();
            int num2 = stack.pop();
            stack.push(num2 - num1);
        } else if (element.equals("*")) {
            stack.push(stack.pop() * stack.pop());
        } else if (element.equals("/")) {
            int num1 = stack.pop();
            int num2 = stack.pop();
            stack.push(num2 / num1);

        } else {
            stack.push(Integer.valueOf(element));
        }
    }
    return stack.peek();
}
}