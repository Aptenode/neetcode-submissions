class Solution {
public int largestRectangleArea(int[] heights) {

	Stack<int[]> stack = new Stack<>();
	int record = 0;
	//7 1 7 2 2 4
	//      ^
	//0 1 2 3 4 5
	//{[1,0],[2,2],[2,4],[4,5]} 
	// record=7

	for(int i = 0; i < heights.length; i++) {
		int startLocation = i;
		while(!stack.isEmpty() && heights[i] < stack.peek()[0]) {
			startLocation = stack.peek()[1];
			int currentArea = (i - startLocation) * stack.pop()[0];
			record = Math.max(record, currentArea);
		}
		stack.push(new int[] {heights[i], startLocation});
	}

	//{[1,0],[2,2],[2,4]}
	while(!stack.isEmpty()) {
		int[] currentVal = stack.pop();
		int currentArea = (heights.length - currentVal[1]) * currentVal[0];
		record = Math.max(record, currentArea);
	}


	return record;

}
}
