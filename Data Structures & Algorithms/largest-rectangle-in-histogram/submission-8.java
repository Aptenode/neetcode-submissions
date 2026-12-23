class Solution {
public int largestRectangleArea(int[] heights) {
	Stack<int[]> stack = new Stack<>();
	int maxArea = 0;	

        // [7,1,7,2,2,4]
	for (int i = 0; i < heights.length; i++) {
		int currentHeight = heights[i];
		int beginingOfArea = i;
		while(!stack.isEmpty() && currentHeight < stack.peek()[0]) {
			int[] previousElement = stack.pop();
			int previousHeight = previousElement[0];
			int previousAreaBegining = previousElement[1];
			beginingOfArea = previousAreaBegining;
			maxArea = Math.max(maxArea, (i - previousAreaBegining) * previousHeight);
		}
		
		stack.push(new int[]{currentHeight, beginingOfArea});
	}

	while(!stack.isEmpty()) {
		int[] currentElement = stack.pop();
		int currentHeight = currentElement[0];
		int currentAreaBegining = currentElement[1];
		int currentArea = currentHeight * (heights.length - currentAreaBegining);
		maxArea = Math.max(maxArea, currentArea);
	}

	return maxArea;
}
}
