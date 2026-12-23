
class Solution {
    public int maxArea(int[] heights) {

	int left = 0;
	int right = heights.length - 1;

    // [1,7,2,5,4,7,3,6]

	int maxAreaValue = 0;

 	while (left < right) {
		int width = right - left;
		int smallestSide = Math.min(heights[left], heights[right]);
		int area = width * smallestSide;
		
		if (area > maxAreaValue) {
			maxAreaValue = area;
		}
		
		if (smallestSide == heights[right]) {
			right--;
		} else {
			left++;
		}
	}
	
	return maxAreaValue;
}
}
