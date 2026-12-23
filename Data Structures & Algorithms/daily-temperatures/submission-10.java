class Solution {
public int[] dailyTemperatures(int[] temperatures) {
	if (temperatures.length < 2) {
		return new int [] {0};
	}
	
	Stack<Integer> stack = new Stack<>();
	int[] result = new int[temperatures.length];
	
	// 30,38,30,36,35,40,28
	//                 I
	// 38 36 35  
	//  1  3  4
	// 1,0,1,0,0,0	
	
	for(int i = 0; i < temperatures.length; i++) {
		int currentTemp = temperatures[i];
		while(!stack.isEmpty() && temperatures[stack.peek()] < currentTemp) {
			result[stack.peek()] = i - stack.pop(); 
		}
		stack.push(i);
	}

	return result;
} 
}
