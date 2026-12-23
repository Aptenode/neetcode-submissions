class Solution {
public int[] dailyTemperatures(int[] temperatures) {
	int[] result = new int[temperatures.length];
	Stack<Integer> stack = new Stack<>();
	
	//30  38  30  36  35  40  28
	//                     ^
	// 0   1   2   3   4   5   6
	//[4,3,1]
	// 1   5   1   0   1   0   0
	
	for(int i = 0; i < temperatures.length; i++) {
		while (!stack.isEmpty() && temperatures[i] > temperatures[stack.peek()]) {
			result[stack.peek()] = i - stack.pop();
		}

		stack.push(i);
	}

    return result;
	
}
}
