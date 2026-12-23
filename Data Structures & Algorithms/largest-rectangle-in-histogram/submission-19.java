class Solution {

/*

I'm thinking instantly to use a stack of int[], with the location index of the width and the height.

with a min loop i'm gonna run through each input value and store the current element in the stack.
At each insertion i have to think if the new value is higher than the previsous.If its i stack it withe the current index as width. if it's not i have a nested loop to pop all the value in the stack higher than the current one, and i'm gonna at this time to do the math to find the new record area, and i finish by storing the new value at the index of the last pop value.

After that i have to run through the stack until it empty. for each value i have to calculate the area and compare it with the record. I just have to substract the length of the input with the index of the current element in the stack to get the width.

       7,1,7,2,2,4
                 ^
       0 1 2 3 4 5
stack=[1,0][2,2][2,4][4,5]
maxArea=7

time: O(n), where n is the length of the input. I'm gonna run through the input once.
space O(n) where n is the number of element that in worst case is going to be store in the stack.


*/

private final static int HEIGHT = 0;
private final static int WIDTH = 1;


/*
       7,1,7,2,2,4
                 ^
       0 1 2 3 4 5

stack=[1,0][2,2]
             ^



maxArea=8
*/


public int largestRectangleArea(int[] heights) {
    
	Stack<int[]> stack = new Stack<>();
	int maxArea = 0;

	for(int i = 0; i < heights.length; i++) {
		int currentHeight = heights[i];
		int currentWidth = i;
		while(!stack.isEmpty() && currentHeight < stack.peek()[HEIGHT]) {
			int[] element = stack.pop();
			int width = element[WIDTH];
			int height= element[HEIGHT];
			int area = (i - width) * height;
			maxArea = Math.max(maxArea, area);

			currentWidth = width;
		}		

		stack.push(new int[] {currentHeight, currentWidth});
	}

	while(!stack.isEmpty()) {
		int[] element = stack.pop();
		int width = element[WIDTH];
		int height= element[HEIGHT];
		int area = (heights.length - width) * height;
		maxArea = Math.max(maxArea, area);
	}
	
	return maxArea;
}
}












