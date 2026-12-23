class Solution {

/*

time: O(n), where n is the number of element of the input. we are going to run through all the array and temporary store value in a stack and unstack if needed.
space: O(n) in worst case we are going to store all the elements in the stack.

*/


/*
30,38,30,36,35,40,28
                ^
 0  1  2  3  4  5  6

stack[{35,4}{36,3}{38,1}]

res[1,4,1,2,1,0,0]

*/

public int[] dailyTemperatures(int[] temperatures) {
	int[] result = new int[temperatures.length];
	Stack<int[]> stack = new Stack<>();


	for(int i = 0; i < temperatures.length; i++) {
		int currentTemp = temperatures[i];
		while(!stack.isEmpty() && currentTemp > stack.peek()[0]) {
			int previousLoc = stack.pop()[1];
			result[previousLoc] = i - previousLoc;
		}

		stack.add(new int[] {currentTemp, i});
	}

	return result;
}
}
