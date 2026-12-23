class Solution {
public int largestRectangleArea(int[] heights) {
	Stack<int[]> stack = new Stack<>();
	int maxArea = 0;


	// 7  1  7  2  2  4
	//                I
	// {1, 0} {2, 2} {2, 4} {4, 5}
	// 0  1  2  3  4  5

	for(int i = 0; i < heights.length; i++) {
		int currentHeight = heights[i];
		int beginingOfHeight = i;
		while (!stack.isEmpty() && stack.peek()[0] > currentHeight) {
			int[] previousElement = stack.pop();
			int previousHeight = previousElement[0];
			int previousHeightLocation = previousElement[1];
			beginingOfHeight = previousHeightLocation;
			int previousArea = (i - previousHeightLocation) * previousHeight;
			maxArea = Math.max(previousArea, maxArea);
			
		}

		stack.push(new int []{currentHeight, beginingOfHeight});
		
	}

	// 7  1  7  2  2  4
	//                I
	// {1, 0} 
	// 0  1  2  3  4  5

	while(!stack.isEmpty()) {
		int[] element = stack.pop();
		int area = (heights.length - element[1]) * element[0];
		maxArea = Math.max(area, maxArea);
	}	
	return maxArea;
}
}
