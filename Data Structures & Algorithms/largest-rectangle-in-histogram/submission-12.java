class Solution {
public int largestRectangleArea(int[] heights) {
	
	Stack<int[]> stack = new Stack<>();
	int maxArea = 0;
	//7  1  7  2  2  4
	//            I()
	//0  1  2  3  4  5
	//{1,0}{2,2}{2,4}{4,5}
	//7
	for (int i = 0; i < heights.length; i++) {
		int currentHeight = heights[i];
		int beginingOfHeight = i;
		while(!stack.isEmpty() && currentHeight < stack.peek()[0]) {
			int[] previousElement = stack.pop();
			int previousHeight = previousElement[0];
			int previousBegining = previousElement[1];
			int area = previousHeight * (i - previousBegining);
			maxArea = Math.max(maxArea, area);
			beginingOfHeight = previousBegining;
		}

		stack.push(new int[] {currentHeight, beginingOfHeight});
	}
	//{1,0}
	//{2,2}
	//7
	while (!stack.isEmpty()) {
		int[] element = stack.pop();
		int currentHeight = element[0];
		int currentBegining = element[1];
		int area = currentHeight * (heights.length - currentBegining);
		maxArea = Math.max(maxArea, area);
	}

	return maxArea;
}
}
