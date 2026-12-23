
class Solution {
    public int maxArea(int[] heights) {
	//1,7,2,5,4,7,3,6
	
	int left = 0;
	int right = heights.length - 1;

	int bestArea = 0;
	
	while (left < right) {
		int width = right - left;
		int smallestSide = Math.min(heights[left], heights[right]);
		int area = width * smallestSide;
		bestArea = Math.max(area, bestArea);
		
		if (smallestSide == heights[left]) {
			left++;
		} else {
			right--;
		}

	}
	
	return bestArea;
}
}
