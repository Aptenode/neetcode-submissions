class Solution {
public int[] dailyTemperatures(int[] temperatures) {
	if (temperatures.length < 2) {
		return new int [] {0};
	}

	Stack<Integer> stack = new Stack();
	int[] result = new int[temperatures.length];
	//30 38 30 36 35 40 28
	// 0  1  2  3  4  5  6
	//          L
// stack =  1  36
//	 = 38  3
//	 = 1   0  1  0  0  0  0
	for(int i = 0; i < temperatures.length; i++) {
		int temperature = temperatures[i];
		while (!stack.isEmpty() && temperatures[stack.peek()] < temperature) {
			result[stack.peek()] = i - stack.pop();
		}	
		stack.push(i);	
	}
	return result;
} 
}
