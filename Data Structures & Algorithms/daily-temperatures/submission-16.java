class Solution {

/*

time: O(n)
space: O(n)


          30  38  30  36  35  40  28
                       ^
           0   1   2   3   4   5   6

           1   0   0   0   0   0   0

stack=[(30,2)(38,1)]


*/

private final int TEMP = 0;
private final int INDEX = 1;

public int[] dailyTemperatures(int[] temperatures) {
	int[] result = new int[temperatures.length];

	Stack<int[]> stack = new Stack<>();

	for(int i = 0; i < temperatures.length; i++) {
		int currentTemp = temperatures[i];
		
		while(!stack.isEmpty() && currentTemp > stack.peek()[TEMP]) {
			int[] previousTemp = stack.pop();
			result[previousTemp[INDEX]] = i - previousTemp[INDEX];
		}

		stack.add(new int[] {currentTemp, i});
	}
    	return result;
}
}
