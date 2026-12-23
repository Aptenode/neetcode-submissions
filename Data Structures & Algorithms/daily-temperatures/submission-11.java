class Solution {
public int[] dailyTemperatures(int[] temperatures) {
	int [] result = new int[temperatures.length];
	Stack<Integer> stack = new Stack<>();
	

	// 30  38  30  36  35  40  28
	//                         I
	//  1
	//  0   1   2   3   4   5   6
	//  1   4   1   2   1   0   0
	for(int i = 0; i < temperatures.length; i++) {
		while(!stack.isEmpty() && temperatures[stack.peek()] < temperatures[i]) {
			result[stack.peek()] = i - stack.pop();
		}
		stack.push(i);
	}

	return result;
}
}
