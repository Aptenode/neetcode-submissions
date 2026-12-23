class Solution {
public int largestRectangleArea(int[] heights) {

	Stack<int[]> stack = new Stack<>();
	int maxArea = 0;

	//7  1  7  2  2  4
	//               I
	//0  1  2  3  4  5
	//{1,0}{2,2}{2,4}{4,5}

	

	//maxArea=7
	
	for (int i = 0; i < heights.length; i++) {
		int currentHeight = heights[i];
		int beginingLocation = i;
		while(!stack.isEmpty() && currentHeight < stack.peek()[0]) {
			int[] previousElement = stack.pop();
			int previousHeight = previousElement[0];
			int previousLocation = previousElement[1];
			int area = previousHeight * (i - previousLocation);
			maxArea = Math.max(maxArea, area);
			beginingLocation = previousLocation;
		}		

		stack.push(new int[] {currentHeight, beginingLocation});
	}

	//{1,0}
	while(!stack.isEmpty()) {
		int[] currentElement = stack.pop();
		int currentHeight = currentElement[0];
		int currentLocation = currentElement[1];
		int area = (heights.length - currentLocation) * currentHeight;
		maxArea = Math.max(maxArea, area);
	}


	return maxArea;

}
}
