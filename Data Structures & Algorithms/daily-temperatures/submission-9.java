class Solution {
public int[] dailyTemperatures(int[] temperatures) {
	if (temperatures.length < 2) {
		return new int[] {0};
	}
	
	int[] result = new int[temperatures.length];
	Stack<Integer> stack = new Stack<>();
	
	//30,38,30,36,35,40,28
	//                I
	// 1  3  5
	//38 36 40
	// 1, 4, 1, 2, 1, 0, 0 
	for (int i = 0; i < temperatures.length; i++) {
		int currentTemp = temperatures[i];

		while(!stack.isEmpty() && currentTemp > temperatures[stack.peek()]) {
			result[stack.peek()] = i - stack.pop();
		}

		stack.push(i);
	}

	return result;
} 
}
