class Solution {
/*     
    time: O(N)
    space: O(N)


    Monotonic Stack

    [30,38,30,36,35,40,28]
                     ^
    [ 1, 0, 1, 0, 1, 0, 0]
      0  1  2  3  4  5  6
    {3,1}
*/

public int[] dailyTemperatures(int[] temperatures) {
    int[] result = new int[temperatures.length];
    Stack<Integer> stack = new Stack<>();

    for(int i = 0; i < temperatures.length; i++) {
        int current = temperatures[i];
        while(!stack.isEmpty() && temperatures[stack.peek()] < current) {
            int previousIndex = stack.pop();
            result[previousIndex] = i - previousIndex;
        }

        stack.push(i);
    }

    return result;
}
}
