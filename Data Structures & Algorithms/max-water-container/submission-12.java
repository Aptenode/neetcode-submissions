
class Solution {
public int maxArea(int[] heights) {
	
	//1  7  2  5  4  7  3  6
	//L                    R
	//0  1  2  3  4  5  6  7

    	int left = 0;
	int right = heights.length - 1;
	int maxAreaRecord = 0;	


	while(left < right) {
		int leftHeight = heights[left];
		int rightHeight = heights[right];
		int smallestSide = Math.min(leftHeight, rightHeight);
		int width = right - left; 
		int currentArea = smallestSide * width;
		maxAreaRecord = Math.max(maxAreaRecord, currentArea);

		if (smallestSide == rightHeight) {
			right--;
		} else {
			left++;
		}
	}

	return maxAreaRecord;
}	
}
	