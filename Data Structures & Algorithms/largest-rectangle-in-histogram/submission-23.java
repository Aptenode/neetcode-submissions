class Solution {


/*

time: O(n)
space: O(n)




7  1  7  2  2  4
               ^
0  1  2  3  4  5

stack[{1,0}{2,2}]
                  ^      
maxArea=7

*/

private final int HEIGHT = 0;
private final int INDEX = 1;

public int largestRectangleArea(int[] heights) {
	Stack<int[]> stack = new Stack<>();

	int maxArea = 0;

	for(int i = 0; i < heights.length; i++) {
		int currentHeight = heights[i];
		int currentIndex = i;

		while(!stack.isEmpty() && currentHeight < stack.peek()[HEIGHT]) {
			int[] previous = stack.pop();
			int previousIndex = previous[INDEX];
			int previousHeight = previous[HEIGHT];
			int width = i - previousIndex;
			maxArea = Math.max(maxArea, previousHeight * width);
			currentIndex = previousIndex;
		}

		stack.push(new int[] {currentHeight, currentIndex});
	}


	while(!stack.isEmpty()) {
		int[] element = stack.pop();
		int currentIndex = element[INDEX];
		int currentHeight = element[HEIGHT];
		int width = heights.length - currentIndex;
		maxArea = Math.max(maxArea, currentHeight * width);
	}

	return maxArea;
}
}
