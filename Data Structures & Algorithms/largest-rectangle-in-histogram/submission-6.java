class Solution {
public int largestRectangleArea(int[] heights) {
	if (heights.length < 2) {
		return heights[0] * 1;
	}
	
	Stack<int[]> stack = new Stack<>();
	int maxArea = 0;


	//2 1 5 6 2 3
	//        I
	//[1,0][5,2][6,3][2,2]
	// 7

	for (int i = 0; i < heights.length; i++) {
		int currentHeight = heights[i];
		int areaBegining = i;
		
		
		while(!stack.isEmpty() && currentHeight < stack.peek()[0]) {
			int[] element = stack.peek();
            int previousHeight =  element[0];
			areaBegining = element[1];
            maxArea = Math.max(maxArea, previousHeight * (i - areaBegining));

			stack.pop();
		}		
		stack.push(new int[] {currentHeight, areaBegining});
	}

	while(!stack.isEmpty()) {
		int [] element = stack.pop();
		maxArea = Math.max(maxArea, element[0] * (heights.length - element[1]));
	}

	return maxArea;
}
}
