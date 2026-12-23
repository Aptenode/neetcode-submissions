class Solution {


/*


I'm instantly thinking of using two pointers. And so we have to calculate the area from the smallest heigh x width between them.
and so store the record and make move our pointers. I'm thinking of make move the smallest pointer first until left >= right;

1,7,2,5,4,7,3,6
  L           R
0 1 2 3 4 5 6 7

record = 36
width = 6
height = 6


time: O(n) where n is the number of element of the input. And so we are running through them only once.
space: O(1) we are going to use only primitive variable so it's fix.

*/


/*

1,7,2,5,4,7,3,6
  L         R
0 1 2 3 4 5 6 7

areaRecord = 36
width = 6
smallestHeight = 6
currentArea=36

*/

public int maxArea(int[] heights) {
	

	int left = 0;
	int right = heights.length - 1;
	int areaRecord = 0;

	while(left < right) {
		
		int width = right - left;
		int smallestHeight = Math.min(heights[left], heights[right]);
		int currentArea = smallestHeight * width;
		areaRecord = Math.max(areaRecord, currentArea);

		if(smallestHeight == heights[left]) {
			left++;
		} else {
			right--;
		}
	}


	return areaRecord;
}	
} 