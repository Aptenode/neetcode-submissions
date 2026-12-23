class Solution {
/*     
    time: O(n)
    space: O(1)

    "1","2","+","3","*","4","-"
                               ^
    [5]
   num1=4
   num2=9
*/
    public int evalRPN(String[] tokens) {
        Stack<Integer> stack = new Stack<>();
        for(String element: tokens) {
            if("+".equals(element)) {
               int num1 = stack.pop();
               int num2 = stack.pop();
               stack.push(num1 + num2); 
            } else if("-".equals(element)) {
               int num1 = stack.pop();
               int num2 = stack.pop();
               stack.push(num2 - num1);
            } else if("*".equals(element)) {
               int num1 = stack.pop();
               int num2 = stack.pop();
               stack.push(num1 * num2);
            } else if("/".equals(element)) {
                int num1 = stack.pop();
               int num2 = stack.pop();
               stack.push(num2 / num1);
            } else {
                stack.push(Integer.parseInt(element));
            }
        }

        return stack.peek();
    }
}
